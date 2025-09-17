public class TestCircle {
    public static void main(String[] args) {
        Circle c = new Circle();
        System.out.println(c.toString());
        System.out.println("Old Color: " + c.getColor());

        c.setColor("Blue");
        System.out.println(c.toString());
        System.out.println("New Color: " + c.getColor());
    }
}
