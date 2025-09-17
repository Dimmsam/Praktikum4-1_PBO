public class TestShape {
    public static void main(String[] args) {
        System.out.println("=== Testing Shape hierarchy (Task 2.1) ===\n");
        
        // Test Shape class
        System.out.println("--- Testing Shape class ---");
        Shape s1 = new Shape();
        System.out.println("s1: " + s1.toString());
        Shape s2 = new Shape("blue", false);
        System.out.println("s2: " + s2.toString());
        
        // Test CircleShape class
        System.out.println("\n--- Testing CircleShape class ---");
        CircleShape c1 = new CircleShape();
        System.out.println("c1: " + c1.toString());
        System.out.println("c1 area: " + c1.getArea());
        System.out.println("c1 perimeter: " + c1.getPerimeter());
        
        CircleShape c2 = new CircleShape(2.0);
        System.out.println("c2: " + c2.toString());
        System.out.println("c2 area: " + c2.getArea());
        System.out.println("c2 perimeter: " + c2.getPerimeter());
        
        CircleShape c3 = new CircleShape(3.0, "yellow", false);
        System.out.println("c3: " + c3.toString());
        System.out.println("c3 area: " + c3.getArea());
        System.out.println("c3 perimeter: " + c3.getPerimeter());
        
        // Test Rectangle class
        System.out.println("\n--- Testing Rectangle class ---");
        Rectangle r1 = new Rectangle();
        System.out.println("r1: " + r1.toString());
        System.out.println("r1 area: " + r1.getArea());
        System.out.println("r1 perimeter: " + r1.getPerimeter());
        
        Rectangle r2 = new Rectangle(2.0, 3.0);
        System.out.println("r2: " + r2.toString());
        System.out.println("r2 area: " + r2.getArea());
        System.out.println("r2 perimeter: " + r2.getPerimeter());
        
        Rectangle r3 = new Rectangle(4.0, 5.0, "purple", true);
        System.out.println("r3: " + r3.toString());
        System.out.println("r3 area: " + r3.getArea());
        System.out.println("r3 perimeter: " + r3.getPerimeter());
        
        // Test Square class
        System.out.println("\n--- Testing Square class ---");
        Square sq1 = new Square();
        System.out.println("sq1: " + sq1.toString());
        System.out.println("sq1 area: " + sq1.getArea());
        System.out.println("sq1 perimeter: " + sq1.getPerimeter());
        
        Square sq2 = new Square(3.0);
        System.out.println("sq2: " + sq2.toString());
        System.out.println("sq2 area: " + sq2.getArea());
        System.out.println("sq2 perimeter: " + sq2.getPerimeter());
        
        Square sq3 = new Square(4.0, "orange", true);
        System.out.println("sq3: " + sq3.toString());
        System.out.println("sq3 area: " + sq3.getArea());
        System.out.println("sq3 perimeter: " + sq3.getPerimeter());
        
        // Test Square's special setters
        System.out.println("\n--- Testing Square's setWidth/setLength ---");
        System.out.println("Before setWidth(5): " + sq3.toString());
        sq3.setWidth(5.0);
        System.out.println("After setWidth(5): " + sq3.toString());
        sq3.setLength(6.0);
        System.out.println("After setLength(6): " + sq3.toString());
    }
}