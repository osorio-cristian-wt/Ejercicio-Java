package interfaces;

/**
 * Extiende Calculable: todo lo vendible tiene precio calculable,
 * pero ademas puede venderse y recibir descuentos.
 */
public interface Vendible extends Calculable {


    /**
     * Realiza la venta de una cantidad determinada del producto.
     */
    void vender(int cantidad);

    /**
     * Aplica un descuento porcentual al precio de venta.
     * @param porcentaje valor entre 0 y 100 (ej. 10 = 10%)
     */
    void aplicarDescuento(double porcentaje);
}
