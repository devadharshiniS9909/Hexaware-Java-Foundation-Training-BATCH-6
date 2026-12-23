package com.assignment;
enum VehicleType {
    CAR(2000),
    BIKE(800),
    VAN(3000);

    double dailyRate;

    VehicleType(double rate) {
        dailyRate = rate;
    }
}

// Interface
interface Insurable {
    void insurance();
}

// Abstract class
abstract class Vehicle {

    private String registrationNumber;
    VehicleType type;

    Vehicle(String registrationNumber, VehicleType type) {

        if (registrationNumber == null ||
            registrationNumber.isEmpty()) {
            throw new IllegalArgumentException("Invalid Registration Number");
        }

        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    abstract double lateFee(int days);
}

// Car class
class Car extends Vehicle implements Insurable {

    Car(String number) {
        super(number, VehicleType.CAR);
    }

    double lateFee(int days) {
        return days * 500;
    }

    public void insurance() {
        System.out.println("Car insurance available");
    }
}

// Bike class
class Bike extends Vehicle {

    Bike(String number) {
        super(number, VehicleType.BIKE);
    }

    double lateFee(int days) {
        return days * 100;
    }
}

// Van class
class Van extends Vehicle implements Insurable {

    Van(String number) {
        super(number, VehicleType.VAN);
    }

    double lateFee(int days) {
        return days * 700;
    }

    public void insurance() {
        System.out.println("Van insurance available");
    }
}

// Customer class
class Customer {

    private String name;

    Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Rental class - HAS-A relationship
class Rental {

    private Vehicle vehicle;
    private Customer customer;

    Rental(Vehicle vehicle, Customer customer) {
        this.vehicle = vehicle;
        this.customer = customer;
    }

    void calculateAmount(int days, int lateDays) {

        double rent = vehicle.type.dailyRate * days;
        double late = vehicle.lateFee(lateDays);
        double total = rent + late;

        System.out.println("\nRENTAL BILL");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Vehicle: " + vehicle.getRegistrationNumber());
        System.out.println("Rental Days: " + days);
        System.out.println("Rent Amount: Rs." + rent);
        System.out.println("Late Fee: Rs." + late);
        System.out.println("Total Amount: Rs." + total);
    }
}

// Separate billing class
class Billing {
    void printMessage() {
        System.out.println("Bill generated successfully");
    }
}

// Main class
public class VehicleRentalApp {

    public static void main(String[] args) {

        Car car = new Car("TN45AB1234");
        Bike bike = new Bike("TN45CD5678");
        Van van = new Van("TN45EF9012");

        Customer customer = new Customer("Arun");

        // Composition
        Rental rental = new Rental(car, customer);

        rental.calculateAmount(3, 2);

        // Insurance
        System.out.println("\nINSURANCE DETAILS");
        car.insurance();
        van.insurance();

        // Billing
        Billing billing = new Billing();
        billing.printMessage();

        // Other vehicle late fees
        System.out.println("\nOTHER VEHICLE LATE FEES");
        System.out.println("Bike Late Fee: Rs." + bike.lateFee(2));
        System.out.println("Van Late Fee: Rs." + van.lateFee(2));
    }
}

