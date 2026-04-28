# Panadería "La Familia" — Ejercicio Java POO

Aplicación de consola en Java que modela una panadería artesanal.  


---

## Estructura del proyecto

```
src/
├── interfaces/
│   ├── Calculable.java         ← contrato mínimo de precio calculable
│   ├── Vendible.java           ← extiende Calculable + vender + descuento
│   └── Stockeable.java         ← contrato de gestión de stock
├── modelo/
│   ├── ProductoPanaderia.java  ← clase padre (herencia + encapsulamiento)
│   ├── Pan.java                ← extends Producto + implements Vendible, Stockeable
│   ├── Croissant.java          ← extends Producto + Composite de Calculables
│   ├── TartaPersonalizada.java ← extends Producto + solo Vendible
│   ├── Ingrediente.java        ← implements Stockeable + Calculable
│   └── GestorStock.java        ← gestión de stock reutilizable (inyectado)
└── app/
    ├── Panaderia.java          ← encapsula catálogo + almacén + mock de datos
    └── App.java                ← punto de entrada, menú interactivo
```

---

## Los cuatro pilares de la POO

### 1. Encapsulamiento

Los atributos de `ProductoPanaderia` son todos `private`. El acceso externo es
**exclusivamente** a través de getters y setters públicos.

```java
// ProductoPanaderia.java
private String nombre;
private double coste;
private double precioVenta;
private double impuesto;
private String descripcion;

public String getNombre() { return nombre; }
public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }
```

La opción 6 del menú (`App`) lo hace visible: muestra cada campo de un producto
llamando a los getters uno por uno, sin acceso directo al atributo.

---

### 2. Herencia (`extends`)

`Pan`, `Croissant` y `TartaPersonalizada` heredan de `ProductoPanaderia`.
Cada subclase reutiliza los atributos y el `toString()` base, y añade su propio
comportamiento.

```
ProductoPanaderia
├── Pan                  (+ stock, + lógica de venta estándar)
├── Croissant            (+ componentes Calculable, precio recursivo)
└── TartaPersonalizada   (+ nombreCliente, + sabor, precio por encargo)
```

`Ingrediente` **no hereda** de `ProductoPanaderia`: es materia prima, no un
producto de venta. Esto demuestra que la herencia solo se usa cuando existe una
relación semántica real (*es-un*), no por conveniencia.

---

### 3. Polimorfismo (`implements`)

Las interfaces `Vendible` y `Stockeable` permiten tratar tipos distintos de forma
uniforme. Cada clase implementa **solo las interfaces que le corresponden**:

| Clase                | `Vendible` | `Stockeable` | `Calculable` |
|----------------------|:----------:|:------------:|:------------:|
| `Pan`                | ✅          | ✅            | ✅ (via Vendible) |
| `Croissant`          | ✅          | ✅            | ✅ (via Vendible) |
| `TartaPersonalizada` | ✅          | ❌            | ✅ (via Vendible) |
| `Ingrediente`        | ❌          | ✅            | ✅            |

```java
// Polimorfismo en acción — App.java
List<Vendible> catalogo = panaderia.getCatalogo();
for (Vendible v : catalogo) {
    System.out.printf("%.2f%n", v.getPrecioFinal()); // distinto resultado según la clase concreta
}

List<Stockeable> almacen = panaderia.getAlmacen();
for (Stockeable s : almacen) {
    System.out.printf("Stock: %d%n", s.getStock()); // Pan, Croissant e Ingrediente conviven
}
// almacen.add(tartaPersonalizada); → ERROR DE COMPILACIÓN: TartaPersonalizada no es Stockeable
```

---

### 4. Abstracción

Las interfaces definen **qué** se puede hacer sin imponer **cómo**.
`Calculable` es el ejemplo más puro: un único método sin implementación,
que luego cada clase concreta resuelve a su manera.

```java
// Ingrediente: precio = costo unitario × proporción usada
public double getPrecioFinal() { return costoUnitario * cantidad; }

// Croissant: precio = base + suma recursiva de componentes
public double getPrecioFinal() {
    double precio = getPrecioVenta() * (1 + getImpuesto());
    for (Calculable c : componentes) precio += c.getPrecioFinal();
    return precio;
}
```

> **Nota de diseño:** No se usa `abstract` en ninguna clase, por consigna del ejercicio.
> La abstracción se logra completamente a través de interfaces.

---

## Patrones de diseño aplicados

### Composite

**Problema:** el precio de un `Croissant Premium` depende de sus ingredientes.
Codificar ese recargo como un `boolean esMantequilla` o un `double recargo` no
escala: ¿qué pasa si tiene varios ingredientes extra?

**Solución:** `Croissant` mantiene una `List<Calculable> componentes`. Cualquier
objeto que implemente `Calculable` puede añadirse como componente, y su precio
se suma de forma recursiva al calcular el precio final del croissant.

```
Croissant Premium
├── getPrecioFinal() base:   $2.999,47  (precioVenta × 1.105)
└── + Mantequilla (50g):     $  225,00  (4500 $/kg × 0.05 kg)
                            ───────────
                    Total:   $3.224,47
```

```java
// Panaderia.java — composición en el mock
Croissant croissantPremium = new Croissant("Croissant Premium", ...);
croissantPremium.addComponente(new Ingrediente("Mantequilla", "kg", 0, 4500, 0.05));
```

El patrón es extensible: se pueden añadir más ingredientes con otro
`addComponente()` sin modificar `Croissant`.

---

### Inyección de Dependencias (Dependency Injection)

**Problema:** `Pan` y `Croissant` tenían duplicada la misma lógica de gestión
de stock (`agregarStock`, `reducirStock`, `getStock`).

**Solución:** se extrajo esa lógica a `GestorStock implements Stockeable` y se
**inyecta por composición** en el constructor de `Pan` y `Croissant`.

```java
// GestorStock.java — clase reutilizable con la lógica de stock
public class GestorStock implements Stockeable { ... }

// Pan.java — recibe la dependencia, no la crea manualmente
public class Pan extends ProductoPanaderia implements Vendible, Stockeable {
    private final GestorStock gestorStock;  // inyectado en el constructor

    public Pan(..., int stockInicial) {
        super(...);
        this.gestorStock = new GestorStock(getNombre(), stockInicial); // inyección
    }

    @Override public int getStock()                { return gestorStock.getStock(); }
    @Override public void agregarStock(int n)      { gestorStock.agregarStock(n); }
    @Override public void reducirStock(int n)      { gestorStock.reducirStock(n); }
}
```

**Ventaja:** si mañana se quiere cambiar la lógica de stock (por ejemplo,
agregar un límite máximo), se modifica solo `GestorStock` sin tocar `Pan`
ni `Croissant`.

---

### Factory Method (implícito en `Panaderia`)

**Problema:** `App` no debería saber cómo crear los productos ni con qué datos
inicializarlos. Crear los objetos directamente en `App` acoplaría la lógica
de negocio a la capa de presentación.

**Solución:** `Panaderia.inicializarDatos()` actúa como **Factory**: centraliza
la creación de todos los objetos del dominio y los expone ya ensamblados a través
de `getCatalogo()` y `getAlmacen()`.

```java
// App.java — no sabe nada de cómo se construyen los productos
Panaderia panaderia = new Panaderia("La Familia");
panaderia.inicializarDatos(); // delega la creación completamente

List<Vendible> catalogo = panaderia.getCatalogo(); // recibe objetos listos
```

Esto permite cambiar el mock de datos (o conectar una base de datos en el futuro)
sin modificar ninguna línea de `App`.

---

## Diagrama de relaciones

```
          «interface»          «interface»
          Calculable            Stockeable
              ▲                     ▲
              │extends              │implements
          «interface»          GestorStock
           Vendible             (inyectado en Pan y Croissant)
              ▲
              │implements
    ┌─────────┼─────────────────┐
    │         │                 │
   Pan    Croissant    TartaPersonalizada
    │         │
    └────┬────┘
         │extends
  ProductoPanaderia

Ingrediente ──implements──▶ Stockeable
Ingrediente ──implements──▶ Calculable
Croissant   ──contiene──▶  List<Calculable>   ← patrón Composite
```

---

## Cómo ejecutar

```bash
# Compilar (desde la raíz del proyecto)
javac -d out -sourcepath src src/app/App.java

# Ejecutar
java -cp out app.App
```
