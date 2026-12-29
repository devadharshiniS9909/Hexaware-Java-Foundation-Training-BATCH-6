package ServerLogAnalytics;

import java.nio.file.*;
import java.util.*;
import java.util.stream.*;
import java.io.IOException;

public class ServerLogAnalytics {

    record LogEntry(String time, String level, String service,
                    double response, String message) {}

    public static void main(String[] args) throws IOException {

        List<LogEntry> logs = Files.lines(Path.of("server.log"))
                .map(line -> {
                    try {
                        String[] data = line.split(",", 5);

                        return new LogEntry(
                                data[0],
                                data[1],
                                data[2],
                                Double.parseDouble(data[3]),
                                data[4]
                        );

                    } catch (Exception e) {
                        System.out.println("Invalid log: " + line);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .toList();

        System.out.println("\nFirst 10 Error Messages:");

        logs.stream()
                .filter(l -> l.level().equals("ERROR"))
                .map(LogEntry::message)
                .distinct()
                .limit(10)
                .forEach(System.out::println);

        System.out.println("\nErrors Per Hour:");

        Map<String, Long> errorsPerHour = logs.stream()
                .filter(l -> l.level().equals("ERROR"))
                .collect(Collectors.groupingBy(
                        l -> l.time().substring(11, 13),
                        Collectors.counting()
                ));

        errorsPerHour.forEach((hour, count) ->
                System.out.println(hour + ":00 = " + count));

        System.out.println("\nAverage Response Time Per Service:");

        Map<String, Double> average = logs.stream()
                .collect(Collectors.groupingBy(
                        LogEntry::service,
                        Collectors.averagingDouble(LogEntry::response)
                ));

        average.forEach((service, time) ->
                System.out.println(service + " = " + time));

        System.out.println("\nMaximum Response Time Using reduce:");

        double max1 = logs.stream()
                .map(LogEntry::response)
                .reduce(0.0, Math::max);

        System.out.println(max1);

        System.out.println("\nMaximum Using max():");

        double max2 = logs.stream()
                .mapToDouble(LogEntry::response)
                .max()
                .orElse(0);

        System.out.println(max2);

        System.out.println("\nService List:");

        String services = logs.stream()
                .map(LogEntry::service)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));

        System.out.println(services);

        System.out.println("\nParallel Stream Result:");

        long count = logs.parallelStream()
                .filter(l -> l.level().equals("ERROR"))
                .count();

        System.out.println("Total Errors = " + count);

        System.out.println("\nLoop Version:");

        long errorCount = 0;

        for (LogEntry log : logs) {
            if (log.level().equals("ERROR")) {
                errorCount++;
            }
        }

        System.out.println("Total Errors = " + errorCount);
    }
}
