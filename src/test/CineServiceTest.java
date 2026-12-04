package test;

import model.ProductoDulceria;
import service.CineService;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CineServiceTest {

    private final CineService cineService = new CineService();

    @Test
    void testCalcularTotalConListaNula() {
        double resultado = cineService.calcularTotal(2, 85.0, null);
        assertEquals(170.0, resultado);
    }

    @Test
    void testCalcularTotalSoloDulceria() {
        List<ProductoDulceria> productos = Arrays.asList(
            new ProductoDulceria(1, "Palomitas Grandes", "Un bote de palomitas grendes.", 75.0),
            new ProductoDulceria(2, "Refresco", "Un refresco normal.", 50.0)
        );
        double resultado = cineService.calcularTotal(0, 0.0, productos);
        assertEquals(125.0, resultado);
    }

    @Test
    void testCalcularTotalBoletosYDulceria() {
        List<ProductoDulceria> productos = Arrays.asList(
            new ProductoDulceria(1, "Combo Pareja", "Palomitas grandes y 2 refrescos.", 150.0)
        );
        double resultado = cineService.calcularTotal(2, 85.0, productos);
        assertEquals(320.0, resultado);
    }

    @Test
    void testDulceriaRechazaClienteVacio() {
        List<ProductoDulceria> productos = Arrays.asList(
            new ProductoDulceria(1, "Refresco", "Un refresco normal.", 50.0)
        );
        assertThrows(IllegalArgumentException.class, () -> {
            cineService.procesarCompraDulceria("   ", productos);
        });
    }

    @Test
    void testDulceriaRechazaListaVacia() {
        assertThrows(IllegalArgumentException.class, () -> {
            cineService.procesarCompraDulceria("Ana", Collections.emptyList());
        });
    }
}