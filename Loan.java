package loan_eligibility_engine;
import java.util.*;
public class Loan {

    public static void main(String[] args) {
        int approvalCount = 0;
        int dailyLimit = 5;

        // Ten applicants
        int[] ages = {25, 19, 35, 45, 28, 62, 30, 40, 22, 50};
        double[] incomes = {50000, 30000, 60000, 70000, 0, 80000, 45000, 55000, 35000, 90000};
        int[] scores = {750, 650, 820, 500, 720, 780, 680, 900, 400, 800};
        double[] emis = {10000, 5000, 15000, 20000, 0, 10000, 8000, 12000, 7000, 15000};
        String[] jobs = {"Salaried", "Self", "Salaried", "Salaried", "Self",
                         "Salaried", "Self", "Salaried", "Salaried", "Salaried"};
        int[] existingLoans = {1, 0, 2, 3, 1, 1, 2, 0, 1, 2};

        System.out.printf("%-10s %-12s %-12s %-15s %-15s%n",
                "Applicant", "Age", "Income", "Credit Score", "Decision");

        for (int i = 0; i < 10; i++) {
            if (approvalCount == dailyLimit) {
                System.out.println("Daily approval limit reached!");
                break;
            }
            if (ages[i] < 0 || scores[i] < 300 || scores[i] > 900
                    || incomes[i] < 0 || emis[i] < 0) {
                System.out.println("Applicant " + (i + 1) + " Invalid Record");
                continue;
            }

            String decision = "Rejected";
            double ratio = 0;

            if (ages[i] >= 21 && ages[i] <= 60) {
                if (incomes[i] > 0) {
                    ratio = emis[i] / incomes[i];
                    if (ratio <= 0.40) {
                        if (scores[i] >= 700) {
                            if (jobs[i].equals("Salaried")|| jobs[i].equals("Self")) {
                                if (existingLoans[i] <= 2) {
                                    decision = "Approved";
                                    approvalCount++;
                                }
                            }
                        }
                    }
                }
            }

            String creditBand = "";
            if (scores[i] >= 750 && scores[i] <= 900) {
                creditBand = "Premium";
            }
            else if (scores[i] >= 700 && scores[i] < 750) {
                creditBand = "Standard";
            }
            else if (scores[i] >= 650 && scores[i] < 700) {
                creditBand = "Basic";
            }
            else {
                creditBand = "Low";
            }

            String product = switch (creditBand) {
                case "Premium" -> "Premium Loan";
                case "Standard" -> "Standard Loan";
                case "Basic" -> "Basic Loan";
                default -> "Not Eligible";
            };
            double interestRate = switch (creditBand) {
            case "Premium" -> 8.5;
            case "Standard" -> 9.5;
            case "Basic" -> 11.0;
            default -> 13.0;
            };

            System.out.printf("%-10d %-12d %-12.2f %-15d %-15s%n",
                    (i + 1), ages[i], incomes[i], scores[i], decision);

            System.out.println("Product: " + product
                    + " | Interest Rate: " + interestRate + "%");
        }

        System.out.println("\nTotal Approved: " + approvalCount);
    }
}

