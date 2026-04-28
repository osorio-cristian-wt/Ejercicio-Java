package modelo;

import interfaces.Calculable;
import interfaces.Stockeable;

// Materia prima — implementa Stockeable y Calculable (puede ser componente de un producto compuesto)
public class Ingrediente implements Stockeable, Calculable {

    private String nombre;
    private String unidad;       // "kg", "litros", "unidades", etc.
    private int stock;
    private double costoUnitario;
    private double cantidad; // proporcion usada por unidad de producto (ej. 0.05 = 50g de mantequilla)

    public Ingrediente(String nombre, String unidad, int stockInicial, double costoUnitario) {
        this(nombre, unidad, stockInicial, costoUnitario, 1.0);
    }

    public Ingrediente(String nombre, String unidad, int stockInicial, double costoUnitario, double cantidad) {
        this.nombre = nombre;
        this.unidad = unidad;
        this.stock = stockInicial;
        this.costoUnitario = costoUnitario;
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        this.cantidad = cantidad;
    }

    // ── Getters / Setters ─────────────────────────────────────

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        this.cantidad = cantidad;
    }

    // ── Calculable ────────────────────────────────────────────

    /**
     * Costo que aporta este ingrediente a un producto compuesto.
     * Para ingredientes de almacen (cantidad=1.0): devuelve el costo unitario completo.
     * Para componentes de receta: devuelve costoUnitario * cantidad (ej. 4500 * 0.05 = 225).
     */
    @Override
    public double getPrecioFinal() {
        return costoUnitario * cantidad;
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
        System.out.printf("Ingrediente %s: +%d %s. Total: %d %s%n",
                nombre, cantidad, unidad, stock, unidad);
    }

    @Override
    public void reducirStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a reducir debe ser mayor a 0.");
            return;
        }
        if (cantidad > stock) {
            System.out.println("No hay suficiente stock de " + nombre + " para reducir.");
            return;
        }
        stock -= cantidad;
        System.out.printf("Ingrediente %s: -%d %s. Restante: %d %s%n",
                nombre, cantidad, unidad, stock, unidad);
    }

    @Override
    public String toString() {
        return String.format("[Ingrediente: %s] Stock: %d %s | Costo unitario: $%.2f",
                nombre, stock, unidad, costoUnitario);
    }
}
