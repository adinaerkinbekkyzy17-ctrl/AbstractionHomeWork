public class Rectangle extends Shape{

    public Rectangle(String name, String colour, double perimeter) {
        super(name, colour, perimeter);
    }

    @Override
    public double getPerimeter2() {
        System.out.println("Reactangle");
        return 0;
    }

    @Override
    public String toString() {
        return "Rectangle{} " + super.toString();
    }
}
