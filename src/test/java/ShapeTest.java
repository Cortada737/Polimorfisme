import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShapeTest {
    @Test
    void areaDeCadaFigura() {
        assertEquals(15, new Rectangle(5, 3).area());
        assertEquals(25, new Square(5).area());
        assertEquals(4 * Math.PI, new Circle(2).area(), 1e-10);
        assertEquals(7.5, new Triangle(3, 5).area());
    }

    @Test
    void sumaDeExempleDelProfessor() {
        Shape[] figures = {new Rectangle(5, 3), new Circle(5), new Square(5), new Circle(120)};
        assertEquals(40 + 14425 * Math.PI, Main.sum(figures), 1e-9);
    }

    @Test
    void ordenaPerAreaDeMenorAMajor() {
        Shape cercle = new Circle(1);
        Shape quadrat = new Square(2);
        Shape triangle = new Triangle(3, 2);
        Shape rectangle = new Rectangle(2, 5);
        Shape[] figures = {rectangle, quadrat, cercle, triangle};

        Main.sort(figures);

        assertArrayEquals(new Shape[]{triangle, cercle, quadrat, rectangle}, figures);
    }

    @Test
    void figuresDiferentsAmbLaMateixaArea() {
        Shape quadrat = new Square(3);
        Shape triangle = new Triangle(6, 3);
        assertEquals(0, quadrat.compareTo(triangle));
    }

    @Test
    void vectorBuit() {
        Shape[] figures = {};
        Main.sort(figures);
        assertEquals(0, Main.sum(figures));
    }
}
