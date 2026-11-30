# GestorInventario

Módulo de inventario. Contiene las reglas para calcular precios con descuento,
verificar existencias y generar códigos de lote.

## Documentación

La documentación Javadoc generada está en [`docs/index.html`](docs/index.html).

## Cambios en la versión 1.1

### Defectos corregidos

| Método | Defecto | Corrección |
|---|---|---|
| `calcularPrecioFinal` | Aceptaba descuentos negativos (encarecían el producto) o mayores a 100 % (precio negativo). | Lanza `IllegalArgumentException` si el descuento está fuera de 0–100. |
| `hayStockSuficiente` | Rechazaba pedidos con stock exactamente igual a la cantidad solicitada (`>`). | Usa `>=`. |
| `generarCodigoLote` | Generaba códigos con número de lote 0 o negativo (`ROPA-0`, `ROPA--5`). | Devuelve `null` si el número no es positivo. |

### Agregado

- Pruebas unitarias con JUnit 5 (`src/test/java/GestorInventarioTest.java`): 16 pruebas
  con estructura AAA que cubren casos normales y límite.
- Documentación Javadoc de la clase y sus métodos públicos, con HTML generado en `docs/`.
- Maven Wrapper para compilar y probar sin instalar Maven.
