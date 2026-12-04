package test;

import model.Boleto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BoletoTest {

    @Test
    void testBoletoValido() {
        Boleto boleto = new Boleto("Avengers Doomsday", "A1", 85.0);
        assertTrue(boleto.esBoletoValido());
    }

    @Test
    void testBoletoRechazaAsientoNulo() {
        Boleto boleto = new Boleto("Avengers Doomsday", null, 85.0);
        assertFalse(boleto.esBoletoValido());
    }

    @Test
    void testBoletoRechazaPrecioInvalido() {
        Boleto boleto = new Boleto("Avengers Doomsday", "A1", -10.0);
        assertFalse(boleto.esBoletoValido());
    }
}
