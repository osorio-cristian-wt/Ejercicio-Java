package modelo;

import interfaces.Vendible;

// Solo implementa Vendible — se hace por encargo, no tiene stock previo
public class TartaPersonalizada extends ProductoPanaderia implements Vendible {

    private String nombreCliente;
    private String sabor;

    public TartaPersonalizada(String nombre, double coste, double precioVenta, double impuesto,
                               String descripcion, String nombreCliente, String sabor) {
        super(nombre, coste, precioVenta, impuesto, descripcion);
        this.nombreCliente = nombreCliente;
        this.sabor = sabor;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    // ── Vendible ─────────────────────────────────────────────

    @Override
    public double getPrecioFinal() {
        // Margen alto por personalizacion + impuesto
        return getCoste() * 2.5 * (1 + getImpuesto());
    }

    @Override
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
            return;
        }
        System.out.printf("Encargo registrado: %d tarta(s) de %s para el cliente '%s'. Total: %.2f€%n",
                cantidad, sabor, nombreCliente, getPrecioFinal() * cantidad);
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje <= 0 || porcentaje >= 100) {
            System.out.println("Porcentaje de descuento invalido.");
            return;
        }
        double precioAnterior = getPrecioVenta();
        setPrecioVenta(getPrecioVenta() * (1 - porcentaje / 100));
        System.out.printf("Descuento de cliente frecuente %.0f%% aplicado a %s: %.2f€ -> %.2f€%n",
                porcentaje, getNombre(), precioAnterior, getPrecioVenta());
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Cliente: %s | Sabor: %s | P.Final: %.2f€",
                nombreCliente, sabor, getPrecioFinal());
    }
}
