package UC2;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Uc2 {

    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        public double toInches() {
            return value * 12;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Feet)) return false;
            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        public double toFeet() {
            return value / 12;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Inches)) return false;
            Inches other = (Inches) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }


    public static boolean areEqualInFeet(double f1, double f2) {
        return Double.compare(f1, f2) == 0;
    }

    public static boolean areEqualInInches(double i1, double i2) {
        return Double.compare(i1, i2) == 0;
    }

    public static boolean feetAndInchesEqual(double feet, double inches) {
        return Double.compare(feet * 12, inches) == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter first value:");
            double a = sc.nextDouble();

            System.out.println("Enter second value:");
            double b = sc.nextDouble();

            System.out.println("Choose comparison:");
            System.out.println("f → Feet vs Feet");
            System.out.println("i → Inches vs Inches");
            System.out.println("c → Feet vs Inches");

            char choice = sc.next().charAt(0);

            boolean result;

            switch (choice) {
                case 'f':
                    result = areEqualInFeet(a, b);
                    break;
                case 'i':
                    result = areEqualInInches(a, b);
                    break;
                case 'c':
                    result = feetAndInchesEqual(a, b);
                    break;
                default:
                    System.out.println("Invalid choice");
                    return;
            }

            if (result) {
                System.out.println("Values are equal");
            } else {
                System.out.println("Values are NOT equal");
            }

        } catch (InputMismatchException e) {
            System.out.println("Please enter valid numeric input");
        } finally {
            sc.close();
        }
    }


}