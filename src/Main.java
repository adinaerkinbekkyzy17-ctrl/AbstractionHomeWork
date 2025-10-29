//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape square = new Square("Square", "Blake", 4);
        System.out.println(square);
        square.getPerimeter2();
        Shape tranngle = new Trangle("Trangle", " Blake", 3);
        System.out.println(tranngle);
        tranngle.getPerimeter2();
        Shape pentagon = new Pentagon("Pentagon", "white", 5);
        System.out.println(pentagon);
        pentagon.getPerimeter2();
        Shape circle = new Circle("Circle","white",2 );
        System.out.println(circle);
        circle.getPerimeter2();
        Shape rectangle=new Rectangle("Rectangle","Blue",4);
        System.out.println(rectangle);
        rectangle.getPerimeter2();


    }
}