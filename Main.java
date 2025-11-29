import java.util.Scanner;import java.util.Scanner;

class ShapeCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice = 0;

        while (choice != 4) {
            showMenu();
            System.out.print("Choose a shape by entering the number that is associated with it: ");
            choice = input.nextInt();

            if (choice == 4) {
                System.out.println("Exiting program...");
                break;
            }

            System.out.println("1. Area");
            System.out.println("2. Perimeter / Circumference");
            System.out.print("Choose calculation: ");
            int calc = input.nextInt();

            switch (choice) {
                case 1: // Rectangle
                    System.out.print("Enter the length: ");
                    double length = getPositiveInt(input);

                    System.out.print("Enter the width: ");
                    double width = getPositiveInt(input);

                    if (calc == 1) {
                        System.out.println("Area: " + rectangleArea(length, width));
                    } else {
                        System.out.println("Perimeter: " + rectanglePerimeter(length, width));
                    }
                    break;

                case 2: // Triangle
                    if (calc == 1) { // Area
                        System.out.print("Enter base of the triangle: ");
                        double base = getPositiveInt(input);

                        System.out.print("Enter height of the triangle: ");
                        double height = getPositiveInt(input);

                        System.out.println("Area: " + triangleArea(base, height));
                    } else { // Perimeter
                        System.out.print("Enter side a: ");
                        double a = getPositiveInt(input);

                        System.out.print("Enter side b: ");
                        double b = getPositiveInt(input);

                        System.out.print("Enter side c: ");
                        double c = getPositiveInt(input);

                        System.out.println("Perimeter: " + trianglePerimeter(a, b, c));
                    }
                    break;

                case 3: // Circle
                    System.out.print("Enter radius: ");
                    double radius = getPositiveInt(input);

                    if (calc == 1) {
                        System.out.println("Area: " + circleArea(radius));
                    } else {
                        System.out.println("Circumference: " + circleCircumference(radius));
                    }
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }
    }

    // ---- REQUIRED METHODS ----

    public static void showMenu() {
        System.out.println("----- SHAPE CALCULATOR -----");
        System.out.println("1. Rectangle");
        System.out.println("2. Triangle");
        System.out.println("3. Circle");
        System.out.println("4. Exit");
    }

    public static int getPositiveInt(Scanner input) {
        int value = input.nextInt();
        while (value <= 0) {
            System.out.print("Enter a positive number: ");
            value = input.nextInt();
        }
        return value;
    }

    public static double rectangleArea(double length, double width) {
        return length * width;
    }

    public static double rectanglePerimeter(double length, double width) {
        return 2 * (length + width);
    }

    public static double triangleArea(double base, double height) {
        return 0.5 * base * height;
    }

    public static double trianglePerimeter(double a, double b, double c) {
        return a + b + c;
    }

    public static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static double circleCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
}
