import com.backend.Conversor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConversorTest {

    @Test
    void celsiusToFahrenheit() {
        Conversor conversor = new Conversor();
        assertEquals(89.6, conversor.celsiusToFahrenheit(32));
    }

    @Test
    void celsiusToKelvin() {
        Conversor conversor = new Conversor();
        assertEquals(305.15, conversor.celsiusToKelvin(32));
    }

    @Test
    void fahrenheitToCelsius() {
        Conversor conversor = new Conversor();
        assertEquals(0, conversor.fahrenheitToCelsius(32));
    }

    @Test
    void fahrenheitToKelvin() {
        Conversor conversor = new Conversor();
        assertEquals(273.15, conversor.fahrenheitToKelvin(32));
    }

    @Test
    void kelvinToCelsius() {
        Conversor conversor = new Conversor();
        assertEquals(-241.15, conversor.kelvinToCelsius(32));
    }

    @Test
    void kelvinToFahrenheit() {
        Conversor conversor = new Conversor();
        assertEquals(-402.07, conversor.kelvinToFahrenheit(32));
    }
}
