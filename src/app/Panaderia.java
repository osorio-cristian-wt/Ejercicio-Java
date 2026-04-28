package app;

import interfaces.Stockeable;
import interfaces.Vendible;
import modelo.Croissant;
import modelo.Ingrediente;
import modelo.Pan;
import modelo.TartaPersonalizada;

import java.util.ArrayList;
import java.util.List;

public class Panaderia {

    private String nombre;
    private List<Vendible> catalogo;
    private List<Stockeable> almacen;

    public Panaderia(String nombre) {
        this.nombre = nombre;
        this.catalogo = new ArrayList<>();
        this.almacen = new ArrayList<>();
    }

    // ── Inicializacion con datos mock ─────────────────────────────────────────

    public void inicializarDatos() {

        // ── Productos vendibles (tambien stockeables) ──────────────────────────
        // IVA panaderia basica Argentina: 10.5% = 0.105
        // IVA general Argentina: 21% = 0.21

        Pan baguette   = new Pan("Baguette",      600,  1357, 0.105, "Pan frances crujiente, largo y crocante",  40);
        Pan panPueblo  = new Pan("Pan de Pueblo",  900,  1810, 0.105, "Pan rustico de miga gruesa",               25);
        Pan panIntegral= new Pan("Pan Integral",   850,  1629, 0.105, "Pan integral con semillas de lino",        20);

        // Precio base Croissant: 2171 * 1.105 = ~2400 precio final
        Croissant croissant        = new Croissant("Croissant",         1200, 2171, 0.105, "Croissant clasico hojaldrado",               60);

        // Croissant Premium: precio base + getPrecioFinal() de mantequilla (suma recursiva)
        Croissant croissantPremium = new Croissant("Croissant Premium", 1800, 2714, 0.105, "Croissant de mantequilla premium importada", 30);

        // IVA reposteria: 21%
        TartaPersonalizada tartaAna  = new TartaPersonalizada(
                "Tarta Personalizada", 18000, 0, 0.21,
                "Tarta artesanal por encargo", "Ana Torres", "Limon con merengue");
        TartaPersonalizada tartaJavi = new TartaPersonalizada(
                "Tarta Personalizada", 15000, 0, 0.21,
                "Tarta artesanal por encargo", "Javi Ruiz", "Chocolate bitter");

        // ── Ingredientes (solo stockeables + calculables) ─────────────────────
        Ingrediente harina      = new Ingrediente("Harina de trigo", "kg",      150, 800);
        Ingrediente mantequilla = new Ingrediente("Mantequilla",     "kg",       40, 4500);
        Ingrediente huevos      = new Ingrediente("Huevos",          "docenas",  25, 2800);
        Ingrediente azucar      = new Ingrediente("Azucar",          "kg",       60, 1200);
        Ingrediente leche       = new Ingrediente("Leche",           "litros",   50, 1100);

        // El Croissant Premium contiene mantequilla como componente de receta.
        // Se usa un Ingrediente con cantidad=0.05 (50g por unidad), por lo que
        // getPrecioFinal() = 4500 * 0.05 = 225 (costo real de mantequilla por croissant).
        croissantPremium.addComponente(new Ingrediente("Mantequilla", "kg", 0, 4500, 0.05));

        // ── Catalogo: todos los vendibles ─────────────────────────────────────
        catalogo.add(baguette);
        catalogo.add(panPueblo);
        catalogo.add(panIntegral);
        catalogo.add(croissant);
        catalogo.add(croissantPremium);
        catalogo.add(tartaAna);
        catalogo.add(tartaJavi);

        // ── Almacen: productos con stock + ingredientes ───────────────────────
        almacen.add(baguette);
        almacen.add(panPueblo);
        almacen.add(panIntegral);
        almacen.add(croissant);
        almacen.add(croissantPremium);
        almacen.add(harina);
        almacen.add(mantequilla);
        almacen.add(huevos);
        almacen.add(azucar);
        almacen.add(leche);
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public String getNombre() {
        return nombre;
    }

    public List<Vendible> getCatalogo() {
        return catalogo;
    }

    public List<Stockeable> getAlmacen() {
        return almacen;
    }

    public Vendible buscarVendible(int indice) {
        if (indice < 0 || indice >= catalogo.size()) return null;
        return catalogo.get(indice);
    }

    public Stockeable buscarStockeable(int indice) {
        if (indice < 0 || indice >= almacen.size()) return null;
        return almacen.get(indice);
    }
}
