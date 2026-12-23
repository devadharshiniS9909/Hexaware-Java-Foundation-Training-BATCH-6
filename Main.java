package com.assignment;

enum PolicyStatus {
    DRAFT, ACTIVE, LAPSED, CANCELLED
}

// Parent abstract class
abstract class Policy {

    private String policyNumber;
    PolicyStatus status;

    // Constructor with validation
    Policy(String policyNumber, PolicyStatus status) {
        if (policyNumber == null || policyNumber.isEmpty()) {
            throw new IllegalArgumentException("Invalid Policy Number");
        }

        this.policyNumber = policyNumber;
        this.status = status;
    }

    // Getter
    public String getPolicyNumber() {
        return policyNumber;
    }

    abstract double calculatePremium();
}

// Motor Policy
class MotorPolicy extends Policy {

    MotorPolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    double calculatePremium() {
        return 5000;
    }
}

// Health Policy
class HealthPolicy extends Policy {

    HealthPolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    double calculatePremium() {
        return 8000;
    }
}

// Travel Policy
class TravelPolicy extends Policy {

    TravelPolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    double calculatePremium() {
        return 3000;
    }
}

// New Home Policy
class HomePolicy extends Policy {

    HomePolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    double calculatePremium() {
        return 10000;
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        // 1. Array of 8 policies
        Policy[] policies = {
            new MotorPolicy("M101", PolicyStatus.ACTIVE),
            new HealthPolicy("H101", PolicyStatus.ACTIVE),
            new TravelPolicy("T101", PolicyStatus.DRAFT),
            new MotorPolicy("M102", PolicyStatus.LAPSED),
            new HealthPolicy("H102", PolicyStatus.ACTIVE),
            new TravelPolicy("T102", PolicyStatus.CANCELLED),
            new MotorPolicy("M103", PolicyStatus.ACTIVE),
            new HealthPolicy("H103", PolicyStatus.ACTIVE)
        };

        System.out.println("POLICY DETAILS");

        // Runtime polymorphism
        for (Policy p : policies) {
            System.out.println(
                p.getPolicyNumber() + " | " +
                p.status + " | Premium: Rs." +
                p.calculatePremium()
            );
        }

        // 2. Two-dimensional array
        int[][] monthlyCollection = {
            {10000, 15000, 20000},
            {12000, 18000, 22000},
            {9000, 11000, 14000}
        };

        System.out.println("\nREGION COLLECTION");

        for (int i = 0; i < monthlyCollection.length; i++) {
            int total = 0;

            for (int j = 0; j < monthlyCollection[i].length; j++) {
                total += monthlyCollection[i][j];
            }

            System.out.println("Region " + (i + 1) + ": Rs." + total);
        }

        // 3. Jagged array
        int[][] branchCollection = {
            {10000, 15000},
            {12000, 18000, 20000},
            {9000, 11000, 14000, 16000}
        };

        System.out.println("\nBRANCH COLLECTION");

        for (int i = 0; i < branchCollection.length; i++) {
            int total = 0;

            for (int j = 0; j < branchCollection[i].length; j++) {
                total += branchCollection[i][j];
            }

            System.out.println("Region " + (i + 1) +
                               " Total: Rs." + total);
        }

        // 4. Adding new Home Policy
        Policy home = new HomePolicy("HM101", PolicyStatus.ACTIVE);

        System.out.println("\nNEW HOME POLICY");
        System.out.println(home.getPolicyNumber());
        System.out.println("Premium: Rs." + home.calculatePremium());
    }
}

