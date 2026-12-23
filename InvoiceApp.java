package com.assignment;

class InvoiceLine {

    String itemName;
    int quantity;
    double price;

    InvoiceLine(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    double getTotal() {
        return quantity * price;
    }

    public String toString() {
        return itemName + "  " + quantity + "  Rs." + getTotal();
    }
}

class Invoice {

    static int counter;

    static final double TAX_RATE = 0.18;

    static {
        counter = 1000;
    }

    final int invoiceNumber;

    InvoiceLine[] items;

    Invoice(InvoiceLine[] items) {
        counter++;
        invoiceNumber = counter;
        this.items = items;
    }

    double calculateTotal() {
        double total = 0;

        for (InvoiceLine item : items) {
            total += item.getTotal();
        }

        return total;
    }

    double calculateTax() {
        return calculateTotal() * TAX_RATE;
    }

    public String toString() {
        return "Invoice Number: " + invoiceNumber +
               ", Total: Rs." + calculateTotal();
    }
}

class RetailInvoice extends Invoice {

    RetailInvoice(InvoiceLine[] items) {
        super(items);
    }

    void display() {
        System.out.println("RETAIL CUSTOMER INVOICE");
    }
}

class CorporateInvoice extends Invoice {

    CorporateInvoice(InvoiceLine[] items) {
        super(items);
    }

    void display() {
        System.out.println("CORPORATE CUSTOMER INVOICE");
    }
}

public class InvoiceApp {

    public static void main(String[] args) {

        InvoiceLine[] items = new InvoiceLine[1000];

        for (int i = 0; i < 1000; i++) {
            items[i] = new InvoiceLine("Product" + (i + 1), 2, 100);
        }

        long start = System.nanoTime();

        String invoice1 = "";

        for (InvoiceLine item : items) {
            invoice1 = invoice1 + item + "\n";
        }

        long end = System.nanoTime();
        long stringTime = end - start;

        start = System.nanoTime();

        StringBuilder sb = new StringBuilder();

        for (InvoiceLine item : items) {
            sb.append(item).append("\n");
        }

        end = System.nanoTime();
        long builderTime = end - start;

        start = System.nanoTime();

        StringBuffer buffer = new StringBuffer();

        for (InvoiceLine item : items) {
            buffer.append(item).append("\n");
        }

        end = System.nanoTime();
        long bufferTime = end - start;

        System.out.println("EXECUTION TIME");
        System.out.println("String: " + stringTime + " ns");
        System.out.println("StringBuilder: " + builderTime + " ns");
        System.out.println("StringBuffer: " + bufferTime + " ns");

        InvoiceLine[] sample = {
            new InvoiceLine("Laptop", 2, 40000),
            new InvoiceLine("Mouse", 2, 500),
            new InvoiceLine("Keyboard", 1, 1000)
        };

        RetailInvoice invoice = new RetailInvoice(sample);

        System.out.println("\n" + String.format(
            "Invoice Number: %d", invoice.invoiceNumber));

        String report = """
                       CUSTOMER INVOICE
                Item       Qty       Price""";

        System.out.println(report);

        for (InvoiceLine item : sample) {
            System.out.println(String.format(
                "%-12s %-8d Rs.%.2f",
                item.itemName, item.quantity, item.getTotal()));
        }

        System.out.println(String.format(
            "Subtotal: Rs.%.2f", invoice.calculateTotal()));

        System.out.println(String.format(
            "Tax (18%%): Rs.%.2f", invoice.calculateTax()));

        System.out.println(String.format(
            "Grand Total: Rs.%.2f",
            invoice.calculateTotal() + invoice.calculateTax()));

        System.out.println("\nTO STRING");
        System.out.println(invoice);

        System.out.println("\nSTATIC AND FINAL");
        System.out.println("Invoice Counter: " + Invoice.counter);
        System.out.println("Tax Rate: " + Invoice.TAX_RATE);

        System.out.println("\nINVOICE TYPE");

        Invoice inv = invoice;

        if (inv instanceof RetailInvoice r) {
            r.display();
        } else if (inv instanceof CorporateInvoice c) {
            c.display();
        }

        Invoice corporate = new CorporateInvoice(sample);

        if (corporate instanceof CorporateInvoice c) {
            c.display();
        }
    }
}

