public class Circle implements Shape {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Calculate area
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    // Calculate perimeter (circumference)
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    // Return name of shape
    @Override
    public String getName() {
        return "Circle";
    }
}