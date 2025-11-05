public class Rectangle implements Shape {
    private double width;
    private double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Calculate area
    @Override
    public double area() {
        return width * height;
    }

    // Calculate perimeter
    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    // Return name of shape
    @Override
    public String getName() {
        return "Rectangle";
    }
}