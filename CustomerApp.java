package com.assignment;

import java.util.*;

class CustomerInfo {

    private String name;
    private String email;
    private String phone;

    CustomerInfo(String name, String email, String phone) {
        this.name = name;
        this.email = email.trim().toLowerCase();
        this.phone = phone;
    }

    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof CustomerInfo))
            return false;

        CustomerInfo c = (CustomerInfo) obj;

        return email.equals(c.email);
    }

    public int hashCode() {
        return email.hashCode();
    }

    public String toString() {
        return name + " | " + email;
    }
}

record CustomerRecord(String name, String email) {}

interface Notifier {

    void send(String message);

    default void display() {
        System.out.println("Notification sent");
    }

    static void info() {
        System.out.println("Notification Service");
    }
}

class EmailNotifier implements Notifier {

    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsNotifier implements Notifier {

    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

interface VerifiedCustomer {}

@FunctionalInterface
interface WelcomeMessage {
    void show(String name);
}

public class CustomerApp {

    static String cleanName(String name) {
        return name.trim();
    }

    static String[] splitName(String name) {
        return name.trim().split("\\s+");
    }

    static String maskPhone(String phone) {
        return "******" + phone.substring(phone.length() - 4);
    }

    public static void main(String[] args) {

        HashSet<CustomerInfo> customers = new HashSet<>();

        customers.add(new CustomerInfo("Arun", "ARUN@gmail.com", "9876543210"));
        customers.add(new CustomerInfo("Arun Kumar", "arun@gmail.com", "9876543210"));
        customers.add(new CustomerInfo("Priya", "priya@gmail.com", "9876501234"));

        System.out.println("CUSTOMER DETAILS");

        for (CustomerInfo c : customers) {
            System.out.println(c);
        }

        System.out.println("Total Customers: " + customers.size());

        System.out.println("\nRECORD");

        CustomerRecord r1 = new CustomerRecord("Arun", "arun@gmail.com");
        CustomerRecord r2 = new CustomerRecord("Arun", "arun@gmail.com");

        System.out.println(r1);
        System.out.println("Records Equal: " + r1.equals(r2));

        System.out.println("\nSTRING METHODS");

        String name = "  Arun Kumar  ";

        System.out.println("Trim: " + cleanName(name));

        String[] parts = splitName(name);

        System.out.println("First Name: " + parts[0]);
        System.out.println("Last Name: " + parts[1]);

        System.out.println("Masked Phone: " + maskPhone("9876543210"));

        String s = "Hello";
        s.concat(" Java");

        System.out.println("Immutable String: " + s);

        String a = "Java";
        String b = "Java";
        String d = new String("Java");

        System.out.println("a == b: " + (a == b));
        System.out.println("a == d: " + (a == d));
        System.out.println("a.equals(d): " + a.equals(d));

        // 4. Notifier
        System.out.println("\nNOTIFICATION");

        Notifier.info();

        Notifier email = new EmailNotifier();
        email.send("Welcome Customer");
        email.display();

        Notifier sms = new SmsNotifier();
        sms.send("Your OTP is 1234");
        sms.display();

        System.out.println("\nMARKER INTERFACE");

        VerifiedCustomer vc = new VerifiedCustomer() {};
        System.out.println("Customer is verified");

        System.out.println("\nFUNCTIONAL INTERFACE");

        WelcomeMessage msg = n ->
            System.out.println("Welcome " + n);

        msg.show("Arun");
    }
}

