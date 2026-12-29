
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class PaymentFileIngestion {

    static class InvalidAmountException extends Exception {
        InvalidAmountException(String message) {
            super(message);
        }
    }

    static class PaymentException extends Exception {
        PaymentException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class ValidationException extends PaymentException {
        ValidationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class ReconciliationException extends PaymentException {
        ReconciliationException(String message) {
            super(message, null);
        }
    }

    static class AuditWriter implements AutoCloseable {
        public void write(String message) {
            System.out.println(message);
        }

        public void close() {
            System.out.println("Audit Writer Closed");
        }
    }

    public static void main(String[] args) {

        List<String> errors = new ArrayList<>();
        Map<String, Double> payments = new HashMap<>();

        try (
                BufferedReader br = new BufferedReader(new FileReader("payments.csv"));
                AuditWriter audit = new AuditWriter()
        ) {

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                try {
                    String[] data = line.split(",");

                    String id = data[0];
                    double amount;

                    try {
                        amount = Double.parseDouble(data[1]);
                    } catch (NumberFormatException e) {
                        throw new ValidationException("Invalid number: " + id, e);
                    }

                    if (amount <= 0) {
                        throw new InvalidAmountException("Invalid amount: " + id);
                    }

                    String mode = data[2];

                    payments.put(mode, payments.getOrDefault(mode, 0.0) + amount);

                    audit.write("Payment processed: " + id);

                } catch (NumberFormatException e) {
                    errors.add("NumberFormatException");

                } catch (InvalidAmountException e) {
                    errors.add("InvalidAmountException");
                    System.out.println(e.getMessage());

                } catch (ValidationException e) {
                    errors.add("ValidationException");
                    System.out.println(e.getMessage());
                    System.out.println("Cause: " + e.getCause());

                } catch (PaymentException e) {
                    errors.add("PaymentException");
                }
            }

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }

        Map<String, Long> errorSummary = errors.stream()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

        System.out.println("\nError Summary:");

        errorSummary.forEach((key, value) ->
                System.out.println(key + " = " + value));

        System.out.println("\nPayment Mode Total:");

        payments.forEach((key, value) ->
                System.out.println(key + " = " + value));

        try (PrintWriter writer = new PrintWriter("error_report.txt")) {

            writer.println("Error Summary");

            errorSummary.forEach((key, value) ->
                    writer.println(key + " = " + value));

            writer.println("\nPayment Mode Total");

            payments.forEach((key, value) ->
                    writer.println(key + " = " + value));

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
