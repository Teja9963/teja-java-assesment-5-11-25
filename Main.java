import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose a shape to calculate:");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.print("Enter your choice (1 or 2): ");

        int choice = sc.nextInt();
        Shape shape = null;

        switch (choice) {
            case 1:
                System.out.print("Enter radius of the circle: ");
                double radius = sc.nextDouble();
                shape = new Circle(radius);
                break;
            case 2:
                System.out.print("Enter width of the rectangle: ");
                double width = sc.nextDouble();
                System.out.print("Enter height of the rectangle: ");
                double height = sc.nextDouble();
                shape = new Rectangle(width, height);
                break;
            default:
                System.out.println("Invalid choice! Exiting program...");
                sc.close();
                return;
        }

        // Display results
        System.out.println("\n--- Shape Details ---");
        System.out.println("Shape: " + shape.getName());
        System.out.printf("Area: %.2f%n", shape.area());
        System.out.printf("Perimeter: %.2f%n", shape.perimeter());

        sc.close();
    }
}