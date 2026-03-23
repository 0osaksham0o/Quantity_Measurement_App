package UC1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Uc1 {

    static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Feet)) return false;

            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first value: ");
            double first = scanner.nextDouble();

            System.out.print("Enter second value: ");
            double second = scanner.nextDouble();

            Feet feet1 = new Feet(first);
            Feet feet2 = new Feet(second);

            if (feet1.equals(feet2)) {
                System.out.println("Both values are equal");
            } else {
                System.out.println("Values are not equal");
            }

        } catch (InputMismatchException e) {
            System.out.println("Enter numeric values only.");
        } finally {
            scanner.close();
        }
    }
}