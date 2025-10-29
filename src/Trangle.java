public class Trangle extends Shape {
    public Trangle(String name, String colour, double perimeter) {
        super(name, colour, perimeter);
    }

    @Override
    public double getPerimeter2() {
        System.out.println("Trangle");
        return 0;
    }

    @Override
    public String toString() {
        return "Trangle{} " + super.toString();
    }
}