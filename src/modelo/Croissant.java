package modelo;

import interfaces.Calculable;
import interfaces.Stockeable;
import interfaces.Vendible;

import java.util.ArrayList;
import java.util.List;

public class Croissant extends ProductoPanaderia implements Vendible, Stockeable {

    private int stock;
    private List<Calculable> componentes; // sub-productos que suman al precio final

    public Croissant(String nombre, double coste, double precioVenta, double impuesto,
                     String descripcion, int stockInicial) {
        super(nombre, coste, precioVenta, impuesto, descripcion);
        this.stock = stockInicial;
        this.componentes = new ArrayList<>();
    }

    /**
     * Agrega un componente (ingrediente u otro Calculable) al croissant.
     * Su precio se sumara de forma recursiva en getPrecioFinal().
     */
    public void addComponente(Calculable componente) {
        componentes.add(componente);
    }

    public List<Calculable> getComponentes() {
        return componentes;
    }

    // ── Vendible ─────────────────────────────────────────────

    @Override
    public double getPrecioFinal() {
        // Precio base del croissant
        double precio = getPrecioVenta() * (1 + getImpuesto());
        // Suma recursiva: cada componente aporta su propio getPrecioFinal()
        for (Calculable componente : componentes) {
            precio += componente.getPrecioFinal();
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
        System.out.printf("Vendidos %d unidades de %s. Total: $%.2f. Stock restante: %d%n",
                cantidad, getNombre(), getPrecioFinal() * cantidad, stock);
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
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(String.format(" | Stock: %d | P.Final: $%.2f", stock, getPrecioFinal()));
        if (!componentes.isEmpty()) {
            sb.append(" | Componentes: ");
            for (int i = 0; i < componentes.size(); i++) {
                if (i > 0) sb.append(", ");
                // Muestra el nombre del componente si es un Ingrediente
                if (componentes.get(i) instanceof modelo.Ingrediente ing) {
                    sb.append(ing.getNombre()).append(String.format(" ($%.2f)", ing.getPrecioFinal()));
                } else {
                    sb.append(String.format("componente($%.2f)", componentes.get(i).getPrecioFinal()));
                }
            }
        }
        return sb.toString();
    }
}
