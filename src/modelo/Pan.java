package modelo;

import interfaces.Stockeable;
import interfaces.Vendible;

public class Pan extends ProductoPanaderia implements Vendible, Stockeable {

    private final GestorStock gestorStock;

    public Pan(String nombre, double coste, double precioVenta, double impuesto, String descripcion, int stockInicial) {
        super(nombre, coste, precioVenta, impuesto, descripcion);
        this.gestorStock = new GestorStock(getNombre(), stockInicial);
    }

    // ── Vendible ─────────────────────────────────────────────

    @Override
    public double getPrecioFinal() {
        return getPrecioVenta() * (1 + getImpuesto());
    }

    @Override
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
            return;
        }
        if (cantidad > getStock()) {
            System.out.println("Stock insuficiente de " + getNombre() + ". Disponible: " + getStock());
            return;
        }
        reducirStock(cantidad);
        System.out.printf("Vendidos %d unidades de %s. Total: $%.2f. Stock restante: %d%n",
                cantidad, getNombre(), getPrecioFinal() * cantidad, getStock());
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje <= 0 || porcentaje >= 100) {
            System.out.println("Porcentaje de descuento invalido.");
            return;
        }
        double precioAnterior = getPrecioVenta();
        setPrecioVenta(getPrecioVenta() * (1 - porcentaje / 100));
        System.out.printf("Descuento del %.0f%% aplicado a %s: $%.2f -> $%.2f%n",
                porcentaje, getNombre(), precioAnterior, getPrecioVenta());
    }

    // ── Stockeable (delegado a GestorStock) ──────────────────

    @Override
    public int getStock() { return gestorStock.getStock(); }

    @Override
    public void agregarStock(int cantidad) { gestorStock.agregarStock(cantidad); }

    @Override
    public void reducirStock(int cantidad) { gestorStock.reducirStock(cantidad); }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Stock: %d | P.Final: $%.2f", getStock(), getPrecioFinal());
    }
}
