package app;

import interfaces.Stockeable;
import interfaces.Vendible;
import modelo.ProductoPanaderia;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static Panaderia panaderia;

    public static void main(String[] args) {

        panaderia = new Panaderia("La Familia");
        panaderia.inicializarDatos();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Ingresa una opcion: ");
            procesarOpcion(opcion);
        } while (opcion != 0);

        scanner.close();
    }

    // ── Menu principal ────────────────────────────────────────────────────────

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║       Panaderia \"" + panaderia.getNombre() + "\" — Sistema POO       ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.println("║  1. Ver catalogo de productos   [HERENCIA]       ║");
        System.out.println("║  2. Ver inventario de stock     [POLIMORFISMO]   ║");
        System.out.println("║  3. Vender producto             [POLIMORFISMO]   ║");
        System.out.println("║  4. Reponer stock               [POLIMORFISMO]   ║");
        System.out.println("║  5. Aplicar descuento           [POLIMORFISMO]   ║");
        System.out.println("║  6. Detalles de un producto     [ENCAPSULAMIENTO]║");
        System.out.println("║  0. Salir                                        ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> verCatalogo();
            case 2 -> verInventario();
            case 3 -> venderProducto();
            case 4 -> reponerStock();
            case 5 -> aplicarDescuento();
            case 6 -> verDetalles();
            case 0 -> System.out.println("\nHasta luego! Cerrando sistema de \"" + panaderia.getNombre() + "\"...");
            default -> System.out.println("Opcion invalida. Intenta de nuevo.");
        }
    }

    // ── Opcion 1: Ver catalogo ─────────────────────────────────────────────
    // PILAR: HERENCIA — cada subclase sobreescribe toString() con su propia info

    private static void verCatalogo() {
        titulo("CATALOGO DE PRODUCTOS", "HERENCIA — toString() polimórfico de cada subclase");
        List<Vendible> catalogo = panaderia.getCatalogo();
        for (int i = 0; i < catalogo.size(); i++) {
            // Cada elemento llama al toString() de SU propia clase (Pan, Croissant, etc.)
            System.out.printf("  [%d] %s%n", i + 1, catalogo.get(i));
        }
    }

    // ── Opcion 2: Ver inventario ───────────────────────────────────────────
    // PILAR: POLIMORFISMO — iteramos List<Stockeable> sin saber el tipo concreto

    private static void verInventario() {
        titulo("INVENTARIO DE STOCK", "POLIMORFISMO — iterando List<Stockeable> con tipos distintos");
        List<Stockeable> almacen = panaderia.getAlmacen();
        for (int i = 0; i < almacen.size(); i++) {
            // getStock() se llama igual para Pan, Croissant e Ingrediente
            System.out.printf("  [%d] %s  →  Stock: %d%n", i + 1, almacen.get(i), almacen.get(i).getStock());
        }
    }

    // ── Opcion 3: Vender producto ──────────────────────────────────────────
    // PILAR: POLIMORFISMO — vender() se comporta distinto en cada clase concreta

    private static void venderProducto() {
        titulo("VENDER PRODUCTO", "POLIMORFISMO — vender() se comporta distinto segun la clase concreta");
        mostrarCatalogo();
        int idx = leerEntero("Numero de producto: ") - 1;
        Vendible v = panaderia.buscarVendible(idx);
        if (v == null) { System.out.println("Producto no encontrado."); return; }
        int cantidad = leerEntero("Cantidad a vender: ");
        System.out.println();
        v.vender(cantidad); // mismo mensaje, comportamiento especifico de Pan vs Croissant vs Tarta
    }

    // ── Opcion 4: Reponer stock ────────────────────────────────────────────
    // PILAR: POLIMORFISMO — agregarStock() unifica productos e ingredientes bajo Stockeable

    private static void reponerStock() {
        titulo("REPONER STOCK", "POLIMORFISMO — agregarStock() funciona igual para Pan, Croissant e Ingrediente");
        mostrarAlmacen();
        int idx = leerEntero("Numero de item: ") - 1;
        Stockeable s = panaderia.buscarStockeable(idx);
        if (s == null) { System.out.println("Item no encontrado."); return; }
        int cantidad = leerEntero("Cantidad a reponer: ");
        System.out.println();
        s.agregarStock(cantidad);
    }

    // ── Opcion 5: Aplicar descuento ────────────────────────────────────────
    // PILAR: POLIMORFISMO — aplicarDescuento() sobre la interfaz Vendible

    private static void aplicarDescuento() {
        titulo("APLICAR DESCUENTO", "POLIMORFISMO — aplicarDescuento() sobre interfaz Vendible");
        mostrarCatalogo();
        int idx = leerEntero("Numero de producto: ") - 1;
        Vendible v = panaderia.buscarVendible(idx);
        if (v == null) { System.out.println("Producto no encontrado."); return; }
        double pct = leerDecimal("Porcentaje de descuento (ej. 10 = 10%%): ");
        System.out.println();
        v.aplicarDescuento(pct);
    }

    // ── Opcion 6: Detalles de un producto ─────────────────────────────────
    // PILAR: ENCAPSULAMIENTO — accedemos a los datos solo a traves de getters publicos

    private static void verDetalles() {
        titulo("DETALLES DE PRODUCTO", "ENCAPSULAMIENTO — atributos privados accesibles solo via getters");
        mostrarCatalogo();
        int idx = leerEntero("Numero de producto: ") - 1;
        Vendible v = panaderia.buscarVendible(idx);
        if (v == null) { System.out.println("Producto no encontrado."); return; }

        // Solo podemos acceder si el objeto es tambien un ProductoPanaderia (herencia)
        if (v instanceof ProductoPanaderia p) {
            System.out.println();
            System.out.println("  Nombre       : " + p.getNombre());
            System.out.println("  Descripcion  : " + p.getDescripcion());
            System.out.printf( "  Coste prod.  : $%.2f%n", p.getCoste());
            System.out.printf( "  Precio venta : $%.2f%n", p.getPrecioVenta());
            System.out.printf( "  IVA          : %.1f%%%n", p.getImpuesto() * 100);
            System.out.printf( "  Precio final : $%.2f%n", v.getPrecioFinal());
        } else {
            System.out.printf("  Precio final: $%.2f%n", v.getPrecioFinal());
        }
    }

    // ── Helpers de listado ────────────────────────────────────────────────────

    private static void mostrarCatalogo() {
        List<Vendible> catalogo = panaderia.getCatalogo();
        for (int i = 0; i < catalogo.size(); i++) {
            Vendible v = catalogo.get(i);
            String nombre = (v instanceof ProductoPanaderia p) ? p.getNombre() : v.toString();
            System.out.printf("  [%d] %-26s  Precio final: $%.2f%n", i + 1, nombre, v.getPrecioFinal());
        }
    }

    private static void mostrarAlmacen() {
        List<Stockeable> almacen = panaderia.getAlmacen();
        for (int i = 0; i < almacen.size(); i++) {
            System.out.printf("  [%d] %-30s  Stock: %d%n", i + 1, almacen.get(i), almacen.get(i).getStock());
        }
    }

    // ── Helpers de I/O ────────────────────────────────────────────────────────

    private static void titulo(String titulo, String pilar) {
        System.out.println();
        System.out.println("┌─────────────────────────────────────────────────────┐");
        System.out.println("│ " + titulo);
        System.out.println("│ PILAR: " + pilar);
        System.out.println("└─────────────────────────────────────────────────────┘");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            System.out.printf(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido (ej. 10.5).");
            }
        }
    }
}
