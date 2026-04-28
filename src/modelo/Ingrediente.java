package modelo;

import interfaces.Stockeable;

// Materia prima — no es un producto de venta, solo implementa Stockeable
public class Ingrediente implements Stockeable {

    private String nombre;
    private String unidad;       // "kg", "litros", "unidades", etc.
    private int stock;
    private double costoUnitario;

    public Ingrediente(String nombre, String unidad, int stockInicial, double costoUnitario) {
        this.nombre = nombre;
        this.unidad = unidad;
        this.stock = stockInicial;
        this.costoUnitario = costoUnitario;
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
        return String.format("[Ingrediente: %s] Stock: %d %s | Costo unitario: %.2f€",
                nombre, stock, unidad, costoUnitario);
    }
}
