import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private static final double TOLERANCIA = 0.0001;

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // ---------- calcularPrecioFinal ----------

    @Test
    void calcularPrecioFinal_clienteFrecuenteConDescuento_aplicaAmbosDescuentos() {
        // Arrange
        double precioBase = 100.0;
        double porcentajeDescuento = 10.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, true);

        // Assert
        assertEquals(85.5, resultado, TOLERANCIA);
    }

    @Test
    void calcularPrecioFinal_descuentoCero_devuelvePrecioBase() {
        // Arrange
        double precioBase = 200.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 0.0, false);

        // Assert
        assertEquals(200.0, resultado, TOLERANCIA);
    }

    @Test
    void calcularPrecioFinal_descuentoCien_devuelveCero() {
        // Arrange
        double precioBase = 150.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 100.0, false);

        // Assert
        assertEquals(0.0, resultado, TOLERANCIA);
    }

    @Test
    void calcularPrecioFinal_precioNegativo_lanzaExcepcion() {
        // Arrange
        double precioBase = -1.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, 10.0, false));
    }

    @Test
    void calcularPrecioFinal_descuentoNegativo_lanzaExcepcion() {
        // Arrange
        double porcentajeDescuento = -10.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, porcentajeDescuento, false));
    }

    @Test
    void calcularPrecioFinal_descuentoMayorACien_lanzaExcepcion() {
        // Arrange
        double porcentajeDescuento = 150.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, porcentajeDescuento, false));
    }

    // ---------- hayStockSuficiente ----------

    @Test
    void hayStockSuficiente_stockMayorQueSolicitado_devuelveTrue() {
        // Arrange
        int stockActual = 20;
        int cantidadSolicitada = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockIgualASolicitado_devuelveTrue() {
        // Arrange
        int stockActual = 10;
        int cantidadSolicitada = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockMenorQueSolicitado_devuelveFalse() {
        // Arrange
        int stockActual = 3;
        int cantidadSolicitada = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficiente_cantidadCero_devuelveFalse() {
        // Arrange
        int stockActual = 10;
        int cantidadSolicitada = 0;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficiente_stockNegativo_devuelveFalse() {
        // Arrange
        int stockActual = -1;
        int cantidadSolicitada = 1;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(resultado);
    }

    // ---------- generarCodigoLote ----------

    @Test
    void generarCodigoLote_categoriaConEspacios_devuelveCodigoNormalizado() {
        // Arrange
        String categoria = "  ropa ";
        int numero = 7;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("ROPA-7", resultado);
    }

    @Test
    void generarCodigoLote_categoriaNula_devuelveNull() {
        // Arrange
        String categoria = null;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_categoriaVacia_devuelveNull() {
        // Arrange
        String categoria = "   ";

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_numeroCero_devuelveNull() {
        // Arrange
        int numero = 0;

        // Act
        String resultado = gestor.generarCodigoLote("ROPA", numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_numeroNegativo_devuelveNull() {
        // Arrange
        int numero = -5;

        // Act
        String resultado = gestor.generarCodigoLote("ROPA", numero);

        // Assert
        assertNull(resultado);
    }
}
