import java.util.Arrays;

public class Main {
    public static double sum(Shape[] shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.area();
        }
        return total;
    }

    public static void sort(Shape[] shapes) {
        Arrays.sort(shapes);
    }

    public static void print(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.printf("%s → %.2f%n", shape.getClass().getSimpleName(), shape.area());
        }
    }

    public static void main(String[] args) {
        Shape[] v = new Shape[4];
        v[0] = new Rectangle(5, 3);
        v[1] = new Circle(5);
        v[2] = new Square(5);
        v[3] = new Circle(120);

        double res = sum(v);
        System.out.println("sum: " + res);

        System.out.println("Figures inicials");
        print(v);
        sort(v);
        System.out.println("Figures ordenades per àrea");
        print(v);
    }
}
