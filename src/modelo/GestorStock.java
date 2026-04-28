package modelo;

import interfaces.Stockeable;

/**
 * Gestiona el stock de cualquier elemento almacenable.
 * Se inyecta por composicion en Pan y Croissant, eliminando la duplicacion
 * de la logica de stock entre ambas clases.
 */
public class GestorStock implements Stockeable {

    private int stock;
    private final String nombre; // para los mensajes de consola

    public GestorStock(String nombre, int stockInicial) {
        if (stockInicial < 0) throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        this.nombre = nombre;
        this.stock = stockInicial;
    }

    @Override
    public int getStock() {
        return stock;
    }

    @Override
    public void agregarStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a agregar debe ser mayor a 0.");
            return;
        }
        stock += cantidad;
        System.out.printf("Stock de %s actualizado: +%d unidades. Total: %d%n", nombre, cantidad, stock);
    }

    @Override
    public void reducirStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a reducir debe ser mayor a 0.");
            return;
        }
        if (cantidad > stock) {
            System.out.println("No hay suficiente stock para reducir.");
            return;
        }
        stock -= cantidad;
    }
}
