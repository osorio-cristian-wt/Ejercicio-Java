package main;

import interfaces.Stockeable;
import interfaces.Vendible;
import modelo.Croissant;
import modelo.Ingrediente;
import modelo.Pan;
import modelo.TartaPersonalizada;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // ── Creacion de objetos ───────────────────────────────────────────────────

        Pan panBaguette = new Pan("Baguette",     0.40, 1.20, 0.04, "Pan frances crujiente",       30);
        Pan panIntegral = new Pan("Pan Integral", 0.50, 1.50, 0.04, "Pan integral con semillas",   20);

        Croissant croissantSimple      = new Croissant("Croissant Simple",     0.30, 0.90, 0.10, "Croissant clasico",          50, false);
        Croissant croissantMantequilla = new Croissant("Croissant Premium",    0.55, 1.30, 0.10, "Croissant de mantequilla",   25, true);

        TartaPersonalizada tartaChocolate = new TartaPersonalizada(
                "Tarta Personalizada", 8.00, 20.00, 0.10,
                "Tarta por encargo", "Maria Garcia", "Chocolate");

        TartaPersonalizada tartaFresas = new TartaPersonalizada(
                "Tarta Personalizada", 7.00, 18.00, 0.10,
                "Tarta por encargo", "Carlos Lopez", "Fresas con nata");

        Ingrediente harina  = new Ingrediente("Harina de trigo", "kg",      100, 0.60);
        Ingrediente huevos  = new Ingrediente("Huevos",          "docenas",  20, 1.80);
        Ingrediente leche   = new Ingrediente("Leche",           "litros",   30, 0.75);

        separador("PRODUCTOS EN TIENDA");
        System.out.println(panBaguette);
        System.out.println(panIntegral);
        System.out.println(croissantSimple);
        System.out.println(croissantMantequilla);
        System.out.println(tartaChocolate);
        System.out.println(tartaFresas);
        System.out.println(harina);
        System.out.println(huevos);
        System.out.println(leche);

        // ── Polimorfismo con List<Vendible> ───────────────────────────────────────
        // Pan, Croissant y TartaPersonalizada → TODOS son Vendible
        // Ingrediente NO es Vendible, no puede entrar en esta lista

        separador("LISTA DE VENDIBLES — polimorfismo con Vendible");

        List<Vendible> catalogo = new ArrayList<>();
        catalogo.add(panBaguette);
        catalogo.add(panIntegral);
        catalogo.add(croissantSimple);
        catalogo.add(croissantMantequilla);
        catalogo.add(tartaChocolate);
        catalogo.add(tartaFresas);
        // catalogo.add(harina); // ERROR DE COMPILACION: Ingrediente no implementa Vendible

        System.out.println("Precios finales al publico (IVA incluido):");
        for (Vendible v : catalogo) {
            System.out.printf("  -> %.2f€%n", v.getPrecioFinal());
        }

        separador("VENTAS");
        panBaguette.vender(5);
        croissantMantequilla.vender(3);
        tartaChocolate.vender(1);
        panBaguette.vender(100); // stock insuficiente

        separador("DESCUENTOS");
        panIntegral.aplicarDescuento(15);
        tartaFresas.aplicarDescuento(10);

        // ── Polimorfismo con List<Stockeable> ─────────────────────────────────────
        // Pan, Croissant e Ingrediente → TODOS son Stockeable
        // TartaPersonalizada NO es Stockeable, no puede entrar en esta lista

        separador("LISTA DE STOCKEABLES — polimorfismo con Stockeable");

        List<Stockeable> almacen = new ArrayList<>();
        almacen.add(panBaguette);
        almacen.add(panIntegral);
        almacen.add(croissantSimple);
        almacen.add(croissantMantequilla);
        almacen.add(harina);
        almacen.add(huevos);
        almacen.add(leche);
        // almacen.add(tartaChocolate); // ERROR DE COMPILACION: TartaPersonalizada no implementa Stockeable

        System.out.println("Inventario actual:");
        for (Stockeable s : almacen) {
            System.out.printf("  -> Stock: %d%n", s.getStock());
        }

        separador("REPOSICION DE STOCK");
        harina.agregarStock(50);
        panBaguette.agregarStock(20);
        leche.reducirStock(5);
    }

    private static void separador(String titulo) {
        System.out.println();
        System.out.println("═══════════════════════════════════════════════");
        System.out.println("  " + titulo);
        System.out.println("═══════════════════════════════════════════════");
    }
}
