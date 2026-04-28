package modelo;

public class ProductoPanaderia {

    private String nombre;
    private double coste;        // precio de produccion/coste
    private double precioVenta;  // precio base de venta sin impuesto
    private double impuesto;     // porcentaje en decimal: 0.10 = 10%
    private String descripcion;

    public ProductoPanaderia(String nombre, double coste, double precioVenta, double impuesto, String descripcion) {
        this.nombre = nombre;
        setCoste(coste);
        setPrecioVenta(precioVenta);
        setImpuesto(impuesto);
        this.descripcion = descripcion;
    }

    // ── Getters ──────────────────────────────────────────────

    public String getNombre() {
        return nombre;
    }

    public double getCoste() {
        return coste;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // ── Setters ──────────────────────────────────────────────

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCoste(double coste) {
        if (coste < 0) throw new IllegalArgumentException("El coste no puede ser negativo.");
        this.coste = coste;
    }

    public void setPrecioVenta(double precioVenta) {
        if (precioVenta < 0) throw new IllegalArgumentException("El precio de venta no puede ser negativo.");
        this.precioVenta = precioVenta;
    }

    public void setImpuesto(double impuesto) {
        if (impuesto < 0 || impuesto > 1) throw new IllegalArgumentException("El impuesto debe estar entre 0 y 1 (ej. 0.21 para 21%).");
        this.impuesto = impuesto;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // ── toString ─────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format("[%s] Coste: $%.2f | P.Venta base: $%.2f | IVA: %.0f%% | %s",
                nombre, coste, precioVenta, impuesto * 100, descripcion);
    }
}
