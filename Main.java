package billing_calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        double bill = 0;
        if (units <= 100) {
            bill = units * 1.5;
        }
        else if (units <= 200) {
            bill = 100 * 1.5 + (units - 100) * 2.5;
        }
        else if (units <= 400) {
            bill = 100 * 1.5 + 100 * 2.5
                    + (units - 200) * 4;
        }
        else {
            bill = 100 * 1.5 + 100 * 2.5
                    + 200 * 4 + (units - 400) * 6;
        }

        System.out.println("1. Domestic");
        System.out.println("2. Commercial");
        System.out.println("3. Industrial");

        System.out.print("Enter category: ");
        int category = sc.nextInt();

        double fixedCharge = switch (category) {
            case 1 -> 50;
            case 2 -> 150;
            case 3 -> 300;
            default -> 0;
        };
        System.out.print("Late payment? (true/false): ");
        boolean late = sc.nextBoolean();

        System.out.print("Online payment? (true/false): ");
        boolean online = sc.nextBoolean();

        double surcharge = late ? bill * 0.05 : 0;
        double rebate = online ? bill * 0.02 : 0;
        double total = bill + fixedCharge + surcharge - rebate;
        System.out.println("\n----- ELECTRICITY BILL -----");
        System.out.println("Units: " + units);
        System.out.println("Energy Charge: " + bill);
        System.out.println("Fixed Charge: " + fixedCharge);
        System.out.println("Surcharge: " + surcharge);
        System.out.println("Rebate: " + rebate);
        System.out.println("Total Bill: " + total);

        for (int i = 1; i <= 12; i++) {
            System.out.println("Month " + i + ": Rs." + total);
        }
        int reading;
        do {
            System.out.print("\nEnter meter reading (0 to stop): ");
            reading = sc.nextInt();

            if (reading != 0) {
                System.out.println("Reading: " + reading);
            }

        } while (reading != 0);

        int a = 5, b = 2;
        System.out.println("Integer division: " + (a / b));
        System.out.println("Correct division: " + ((double) a / b));

        int max = Integer.MAX_VALUE;
        System.out.println("Overflow: " + (max + 1));
        System.out.println("Correct overflow: " + ((long)max+ 1));

        double value = 125.75;
        System.out.println("Double to int: " + (int)value);
        System.out.println("Original double: " + value);

        sc.close();
    }
}

