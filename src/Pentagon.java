public class Pentagon extends Shape{

    public Pentagon(String name, String colour, double perimeter) {
        super(name, colour, perimeter);
    }

    @Override
    public double getPerimeter2() {
        System.out.println("Penntagon");
        return 0;
    }

    @Override
    public String toString() {
        return "Pentagon{} " + super.toString();
    }
}
