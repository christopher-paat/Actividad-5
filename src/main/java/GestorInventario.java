/**
 * Reglas de negocio del inventario: precios con descuento, verificación de
 * existencias y códigos de lote.
 *
 * @author Christopher Paat
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Crea un gestor de inventario. No requiere configuración porque no guarda estado.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio a cobrar. El 5% de cliente frecuente se aplica sobre
     * el precio ya rebajado, no sobre el precio base.
     *
     * @param precioBase          precio de lista; no puede ser negativo
     * @param porcentajeDescuento descuento promocional de 0 a 100
     * @param esClienteFrecuente  {@code true} para aplicar el 5% adicional
     * @return el precio final con los descuentos aplicados
     * @throws IllegalArgumentException si el precio es negativo o el descuento está
     *         fuera de 0–100, ya que producirían un precio mayor al base o negativo
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si hay existencias para surtir un pedido completo. Un pedido que
     * agota exactamente el stock sí se puede surtir.
     *
     * @param stockActual        unidades disponibles
     * @param cantidadSolicitada unidades pedidas; debe ser mayor a 0
     * @return {@code true} si el stock alcanza; {@code false} si no alcanza o
     *         algún valor es inválido
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código de un lote con formato {@code CATEGORIA-NUMERO}
     * (p. ej. {@code "ROPA-7"}). La categoría se normaliza a mayúsculas y sin
     * espacios para que el mismo lote no tenga códigos distintos.
     *
     * @param categoria categoría del producto
     * @param numero    número de lote; debe ser mayor a 0
     * @return el código del lote, o {@code null} si la categoría es nula o vacía
     *         o el número no es positivo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
