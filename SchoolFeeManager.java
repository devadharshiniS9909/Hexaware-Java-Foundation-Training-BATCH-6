
import java.util.*;
import java.util.function.*;

@FunctionalInterface
interface DiscountRule {

    double apply(double fee);

    default void display(String name) {
        System.out.println(name + " discount applied");
    }
}

class FeeStudent {
    String name;
    double fee;

    FeeStudent(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    FeeStudent(String name) {
        this.name = name;
        this.fee = 5000;
    }

    public String toString() {
        return name + " Fee: " + fee;
    }
}

public class SchoolFeeManager {

    static void printMessage(String msg) {
        System.out.println(msg);
    }

    public static void main(String[] args) {

        // 1. Functional Interface and Three Discounts

        System.out.println("1. DISCOUNT RULES");

        DiscountRule earlyBird = fee -> fee - (fee * 0.10);
        DiscountRule sibling = fee -> fee - (fee * 0.05);
        DiscountRule scholarship = fee -> fee - (fee * 0.20);

        double fee = 10000;

        earlyBird.display("Early Bird");
        fee = earlyBird.apply(fee);
        System.out.println("After Early Bird: " + fee);

        sibling.display("Sibling");
        fee = sibling.apply(fee);
        System.out.println("After Sibling: " + fee);

        scholarship.display("Scholarship");
        fee = scholarship.apply(fee);
        System.out.println("Final Fee: " + fee);


        // 2. Function andThen and compose

        System.out.println("\n2. FUNCTION CHAINING");

        Function<Double, Double> discount10 =
                amount -> amount - amount * 0.10;

        Function<Double, Double> discount20 =
                amount -> amount - amount * 0.20;

        double result1 = discount10.andThen(discount20).apply(10000.0);

        double result2 = discount10.compose(discount20).apply(10000.0);

        System.out.println("andThen Result: " + result1);
        System.out.println("compose Result: " + result2);


        // 3. Lambda, Method Reference and Optional

        System.out.println("\n3. LAMBDA AND OPTIONAL");

        List<FeeStudent> students = Arrays.asList(
                new FeeStudent("Arun", 10000),
                new FeeStudent("Bala", 12000),
                new FeeStudent("Divya", 15000)
        );

        System.out.println("Using Lambda:");

        students.forEach(s -> System.out.println(s));

        System.out.println("Using Method Reference:");

        students.forEach(System.out::println);

        Optional<FeeStudent> found = students.stream()
                .filter(s -> s.name.equals("Arun"))
                .findFirst();

        found.ifPresent(System.out::println);


        // 4. Four Types of Method References

        System.out.println("\n4. METHOD REFERENCES");

        // Static Method Reference

        Consumer<String> c1 = SchoolFeeManager::printMessage;
        c1.accept("Static Method Reference");

        // Bound Instance Method Reference

        SchoolFeeManager obj = new SchoolFeeManager();

        Consumer<String> c2 = obj::instanceMethod;
        c2.accept("Bound Instance Reference");

        // Unbound Instance Method Reference

        Function<String, String> c3 = String::toUpperCase;
        System.out.println(c3.apply("hello"));

        // Constructor Reference

        Function<String, FeeStudent> c4 = FeeStudent::new;
        FeeStudent s = c4.apply("Kavi");
        System.out.println(s);


        // 5. Optional Misuse and Correct Usage

        System.out.println("\n5. OPTIONAL");

        // Misuse

        if (found.isPresent()) {
            System.out.println(found.get());
        }

        // Correct Usage

        found.ifPresent(System.out::println);

        FeeStudent defaultStudent =
                found.orElse(new FeeStudent("Guest", 0));

        System.out.println("Using orElse: " + defaultStudent);

        FeeStudent newStudent = found.orElseThrow(
                () -> new RuntimeException("Student not found")
        );

        System.out.println("Using orElseThrow: " + newStudent);
    }

    void instanceMethod(String msg) {
        System.out.println(msg);
    }
}

