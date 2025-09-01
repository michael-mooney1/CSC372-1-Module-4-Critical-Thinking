package Module4CriticalThinking;

public class Cone extends Shape {
    private double radius;
    private double height;

    // Constructor
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Implement abstract methods
    @Override
    public double surface_area() {
        double slantHeight = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (radius + slantHeight);
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return "Cone:\n" +
               "Radius = " + radius + ", Height = " + height + "\n" +
               "Surface Area = " + surface_area() + "\n" +
               "Volume = " + volume() + "\n";
    }
}
