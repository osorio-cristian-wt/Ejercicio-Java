package interfaces;

/**
 * Contrato minimo para cualquier elemento que tenga un precio calculable.
 * Permite la composicion recursiva de precios:
 * un producto puede contener sub-productos, y su precio final
 * es la suma de su propio valor mas el de cada componente.
 */
public interface Calculable {
    double getPrecioFinal();
}
