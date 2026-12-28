
import java.util.*;

class Ticket {
    int ticketNo;
    String user;
    String summary;
    String category;
    int priority;
    int time;
    boolean resolved;

    Ticket(int ticketNo, String user, String summary, String category,
           int priority, int time, boolean resolved) {
        this.ticketNo = ticketNo;
        this.user = user;
        this.summary = summary;
        this.category = category;
        this.priority = priority;
        this.time = time;
        this.resolved = resolved;
    }

    public String toString() {
        return ticketNo + " " + user + " " + summary +
                " " + category + " P" + priority + " T" + time;
    }

    public boolean equals(Object obj) {
        Ticket t = (Ticket) obj;
        return user.equals(t.user) && summary.equals(t.summary);
    }

    public int hashCode() {
        return Objects.hash(user, summary);
    }
}

public class TicketQueue {
    public static void main(String[] args) {

        List<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101,"Arun","Login issue","Technical",3,1,false));
        tickets.add(new Ticket(102,"Bala","Payment failed","Billing",5,2,false));
        tickets.add(new Ticket(103,"Arun","Login issue","Technical",4,3,false));
        tickets.add(new Ticket(104,"Divya","Network issue","Network",2,4,true));
        tickets.add(new Ticket(105,"Kavi","Password reset","Technical",4,5,false));
        tickets.add(new Ticket(106,"Ravi","Payment failed","Billing",5,6,false));
        tickets.add(new Ticket(107,"Meena","System error","Technical",3,7,true));
        tickets.add(new Ticket(108,"Arun","Email issue","Network",2,8,false));
        tickets.add(new Ticket(109,"Bala","Account locked","Technical",4,9,false));
        tickets.add(new Ticket(110,"Divya","Printer issue","Hardware",1,10,false));
        tickets.add(new Ticket(111,"Kavi","Software error","Technical",3,11,false));
        tickets.add(new Ticket(112,"Ravi","Internet slow","Network",2,12,true));
        tickets.add(new Ticket(113,"Meena","Payment failed","Billing",5,13,false));
        tickets.add(new Ticket(114,"Arun","Hardware issue","Hardware",1,14,false));
        tickets.add(new Ticket(115,"Bala","Email issue","Network",3,15,false));
        tickets.add(new Ticket(116,"Divya","Login issue","Technical",4,16,false));
        tickets.add(new Ticket(117,"Kavi","Account locked","Technical",2,17,true));
        tickets.add(new Ticket(118,"Ravi","Password reset","Technical",4,18,false));
        tickets.add(new Ticket(119,"Meena","Network issue","Network",3,19,false));
        tickets.add(new Ticket(120,"Arun","Payment failed","Billing",5,20,false));
        tickets.add(new Ticket(121,"Bala","Printer issue","Hardware",1,21,false));
        tickets.add(new Ticket(122,"Divya","Software error","Technical",3,22,false));
        tickets.add(new Ticket(123,"Kavi","Internet slow","Network",2,23,false));
        tickets.add(new Ticket(124,"Ravi","Login issue","Technical",4,24,true));
        tickets.add(new Ticket(125,"Meena","Email issue","Network",3,25,false));
        tickets.add(new Ticket(126,"Arun","Password reset","Technical",4,26,false));
        tickets.add(new Ticket(127,"Bala","Network issue","Network",2,27,false));
        tickets.add(new Ticket(128,"Divya","Payment failed","Billing",5,28,false));
        tickets.add(new Ticket(129,"Kavi","Printer issue","Hardware",1,29,false));
        tickets.add(new Ticket(130,"Ravi","Software error","Technical",3,30,false));

        // 1. Remove duplicates using LinkedHashSet

        Set<Ticket> unique = new LinkedHashSet<>(tickets);

        System.out.println("1. UNIQUE TICKETS");
        for (Ticket t : unique) {
            System.out.println(t);
        }

        // 2. Sort using Comparator

        List<Ticket> sorted = new ArrayList<>(unique);

        sorted.sort(
                Comparator.comparingInt((Ticket t) -> t.priority).reversed()
                        .thenComparingInt(t -> t.time)
                        .thenComparingInt(t -> t.ticketNo)
        );

        System.out.println("\n2. SORTED TICKETS");
        for (Ticket t : sorted) {
            System.out.println(t);
        }

        // 3. PriorityQueue

        PriorityQueue<Ticket> queue = new PriorityQueue<>(
                Comparator.comparingInt((Ticket t) -> t.priority).reversed()
                        .thenComparingInt(t -> t.time)
                        .thenComparingInt(t -> t.ticketNo)
        );

        queue.addAll(unique);

        System.out.println("\n3. PRIORITY QUEUE");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

        // 4. HashMap and TreeMap

        HashMap<String, Integer> categoryCount = new HashMap<>();
        TreeMap<String, Integer> userCount = new TreeMap<>();

        for (Ticket t : unique) {
            categoryCount.put(t.category,
                    categoryCount.getOrDefault(t.category, 0) + 1);

            userCount.put(t.user,
                    userCount.getOrDefault(t.user, 0) + 1);
        }

        System.out.println("\n4. CATEGORY COUNT (HashMap)");
        System.out.println(categoryCount);

        System.out.println("USER COUNT (TreeMap)");
        System.out.println(userCount);

        // 5. Remove resolved tickets using Iterator

        Iterator<Ticket> it = unique.iterator();

        while (it.hasNext()) {
            Ticket t = it.next();

            if (t.resolved) {
                it.remove();
            }
        }

        System.out.println("\n5. TICKETS AFTER REMOVING RESOLVED");
        for (Ticket t : unique) {
            System.out.println(t);
        }
    }
}
