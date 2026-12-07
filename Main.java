public class Main {
    public static void main(String[] args) {

        Shape s = new Shape("red", false);
        System.out.println(s);
        System.out.println();

        s.setColor("blue");
        s.setFilled(true);
        System.out.println("Color: " + s.getColor() + ", Filled: " + s.isFilled());
        System.out.println(s);
        System.out.println();

        Shape s0 = new Shape();
        System.out.println(s0);
        System.out.println();

        Circle c = new Circle(4);
        System.out.println(c);
        System.out.printf("Area: %.2f, Perimeter: %.2f%n", c.getArea(), c.getPerimeter());
        System.out.println();

        Rectangle r = new Rectangle(3, 5);
        System.out.println(r);
        System.out.printf("Area: %.2f, Perimeter: %.2f%n", r.getArea(), r.getPerimeter());
        System.out.println();

        Square sq = new Square(5, "black", true);
        System.out.println(sq);
        System.out.printf("Area: %.2f, Perimeter: %.2f%n", sq.getArea(), sq.getPerimeter());
        System.out.println();


    }
}
