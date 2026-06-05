import java.util.Scanner;

public class ShapeCalculator {
    private abstract static class Shape {
        protected abstract double area();
    }

    private static final class Circle extends Shape {
        private final double radius;

        private Circle(double radius) {
            this.radius = radius;
        }

        @Override
        protected double area() {
            return Math.PI * radius * radius;
        }
    }

    private static final class Rectangle extends Shape {
        private final double length;
        private final double width;

        private Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        protected double area() {
            return length * width;
        }
    }

    private static final class Triangle extends Shape {
        private final double base;
        private final double height;

        private Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        protected double area() {
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.print("Choose shape: ");
        int choice = scanner.nextInt();

        Shape shape;
        if (choice == 1) {
            System.out.print("Enter radius: ");
            shape = new Circle(scanner.nextDouble());
        } else if (choice == 2) {
            System.out.print("Enter length: ");
            double length = scanner.nextDouble();
            System.out.print("Enter width: ");
            double width = scanner.nextDouble();
            shape = new Rectangle(length, width);
        } else if (choice == 3) {
            System.out.print("Enter base: ");
            double base = scanner.nextDouble();
            System.out.print("Enter height: ");
            double height = scanner.nextDouble();
            shape = new Triangle(base, height);
        } else {
            System.out.println("Invalid choice");
            return;
        }

        System.out.printf("Area: %.2f%n", shape.area());
    }
}
