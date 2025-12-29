public class Main {

    public static void main(String[] args) {

        Circle circle = new Circle(5);
        System.out.println(circle);
        System.out.println("Circumference: " + circle.circumference());
        System.out.println("Area: " + circle.area());
        System.out.println();

        Cylinder cylinder = new Cylinder(3, 10);
        System.out.println(cylinder);
        System.out.println("Surface area: " + cylinder.sArea());
        System.out.println("Volume: " + cylinder.volume());
    }
}