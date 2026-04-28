package modelo;

import interfaces.Stockeable;
import interfaces.Vendible;

public class Croissant extends ProductoPanaderia implements Vendible, Stockeable {

    private int stock;
    private boolean esMantequilla; // recargo adicional si es de mantequilla premium

    public Croissant(String nombre, double coste, double precioVenta, double impuesto,
                     String descripcion, int stockInicial, boolean esMantequilla) {
        super(nombre, coste, precioVenta, impuesto, descripcion);
        this.stock = stockInicial;
        this.esMantequilla = esMantequilla;
    }

    public boolean isEsMantequilla() {
        return esMantequilla;
    }

    public void setEsMantequilla(boolean esMantequilla) {
        this.esMantequilla = esMantequilla;
    }

    // ── Vendible ─────────────────────────────────────────────

    @Override
    public double getPrecioFinal() {
        double precio = getPrecioVenta() * (1 + getImpuesto());
        if (esMantequilla) {
            precio += 300.0; // recargo por mantequilla premium
        }
        return precio;
    }

    @Override
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
            return;
        }
        if (cantidad > stock) {
            System.out.println("Stock insuficiente de " + getNombre() + ". Disponible: " + stock);
            return;
        }
        reducirStock(cantidad);
        System.out.printf("Vendidos %d unidades de %s%s. Total: %.2f€. Stock restante: %d%n",
                cantidad, getNombre(), esMantequilla ? " (mantequilla)" : "",
                getPrecioFinal() * cantidad, stock);
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje <= 0 || porcentaje >= 100) {
            System.out.println("Porcentaje de descuento invalido.");
            return;
        }
        double precioAnterior = getPrecioVenta();
        setPrecioVenta(getPrecioVenta() * (1 - porcentaje / 100));
        System.out.printf("Descuento del %.0f%% aplicado a %s: %.2f€ -> %.2f€%n",
                porcentaje, getNombre(), precioAnterior, getPrecioVenta());
    }

    // ── Stockeable ───────────────────────────────────────────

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
        System.out.printf("Stock de %s actualizado: +%d unidades. Total: %d%n", getNombre(), cantidad, stock);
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

    @Override
    public String toString() {
        return super.toString() + String.format(" | Mantequilla: %s | Stock: %d | P.Final: %.2f€",
                esMantequilla ? "Si" : "No", stock, getPrecioFinal());
    }
}
