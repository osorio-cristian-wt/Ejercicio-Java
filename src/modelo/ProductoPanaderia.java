package modelo;

public class ProductoPanaderia {

    private String nombre;
    private double coste;        // precio de produccion/coste
    private double precioVenta;  // precio base de venta sin impuesto
    private double impuesto;     // porcentaje en decimal: 0.10 = 10%
    private String descripcion;

    public ProductoPanaderia(String nombre, double coste, double precioVenta, double impuesto, String descripcion) {
        this.nombre = nombre;
        this.coste = coste;
        this.precioVenta = precioVenta;
        this.impuesto = impuesto;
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
        this.coste = coste;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // ── toString ─────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format("[%s] Coste: %.2f€ | P.Venta base: %.2f€ | IVA: %.0f%% | %s",
                nombre, coste, precioVenta, impuesto * 100, descripcion);
    }
}
