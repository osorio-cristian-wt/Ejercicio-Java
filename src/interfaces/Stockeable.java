package interfaces;

public interface Stockeable {

    /**
     * Retorna el stock actual disponible.
     */
    int getStock();

    /**
     * Agrega unidades al stock.
     * @param cantidad número de unidades a agregar
     */
    void agregarStock(int cantidad);

    /**
     * Reduce unidades del stock.
     * @param cantidad número de unidades a reducir
     */
    void reducirStock(int cantidad);
}
