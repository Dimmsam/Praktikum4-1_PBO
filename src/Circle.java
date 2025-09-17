/**
 * The Circle class models a circle with a radius and color.
 */
public class Circle { // Save as "Circle.java"
    private double radius;
    private String color;

    // Constructors (overloaded)
    public Circle() { // 1st (default) constructor
        radius = 1.0;
        color = "red";
    }

    public Circle(double r) { // 2nd constructor
        radius = r;
        color = "red";
    }

    public Circle(double radius, String color) { // TASK 1.1
        this.radius = radius;
        this.color = color;
    }

    public double getRadius() {
        return radius;
    }
    
    /** TASK 1.1 */
    public String getColor() {
        return color;
    }
    
    /** TASK 1.1 */
    public void setColor(String color) {
        this.color = color;
    }

    public double getArea() {
        return radius*radius*Math.PI;
    }

    public String toString() {
        return "Circle[radius=" + radius + " color=" + color + "]";
    }
}