package interfaces;

public interface Vendible {

    /**
     * Retorna el precio final al público (base + impuesto).
     */
    double getPrecioFinal();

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
