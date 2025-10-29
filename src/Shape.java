public abstract class Shape {
    private String name;
    private String colour;
    private double perimeter;

    public void bezParam() {

    }

    public Shape(String name, String colour, double perimeter) {
        this.name = name;
        this.colour = colour;
        this.perimeter = perimeter;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public double getPerimeter() {
        return perimeter;
    }

    public void setPerimeter(double perimeter) {
        this.perimeter = perimeter;
    }
    public abstract double getPerimeter2();

    @Override
    public String toString() {
        return "Shape{" +
                "name='" + name + '\'' +
                ", colour='" + colour + '\'' +
                ", perimeter=" + perimeter +
                '}';
    }
}