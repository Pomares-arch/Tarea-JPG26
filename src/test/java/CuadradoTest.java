import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CuadradoTest {

    @Test
    void testCalcularArea() {
        Cuadrado c = new Cuadrado(4.0);
        assertEquals(16.0, c.calcularArea());
    }

    @Test
    void testCalcularPerimetro() {
        Cuadrado c = new Cuadrado(4.0);
        assertEquals(16.0, c.calcularPerimetro());
    }
}
