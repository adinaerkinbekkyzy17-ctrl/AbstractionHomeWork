public class Circle extends Shape{
    public Circle(String name, String colour, double perimeter) {
        super(name, colour, perimeter);
    }

    @Override
    public double getPerimeter2() {
        System.out.println("circle");
        return 0;
    }

    @Override
    public String toString() {
        return "Circle{} " + super.toString();
    }
}
