// 1. La clase Producto que implementa PROTOTYPE (Cloneable)
class FastFoodCombo implements Cloneable {
    private String burger;
    private String fries;
    private String drink;
    private String extra;

    public FastFoodCombo() {
    }

    // Setters
    public void setBurger(String burger) {
        this.burger = burger;
    }

    public void setFries(String fries) {
        this.fries = fries;
    }

    public void setDrink(String drink) {
        this.drink = drink;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    // Implementación del Patrón Prototype (Método para clonar)
    @Override
    public FastFoodCombo clone() {
        try {
            // Retorna una copia exacta del combo en memoria
            return (FastFoodCombo) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Error al clonar el combo", e);
        }
    }

    @Override
    public String toString() {
        return "Combo [Principal=" + burger + ", Acompanamiento=" + fries +
                ", Bebida=" + drink + ", Extra=" + extra + "]";
    }
}

// 2. La clase que implementa el patrón BUILDER
class ComboBuilder {
    private FastFoodCombo combo;

    // Constructor 1: Para crear un combo desde cero
    public ComboBuilder() {
        this.combo = new FastFoodCombo();
    }

    // Constructor 2: ¡Aquí ocurre la magia! Recibe un PROTOTIPO.
    // Clona el combo base para empezar a construir sobre él.
    public ComboBuilder(FastFoodCombo prototype) {
        this.combo = prototype.clone();
    }

    // Métodos del Builder para ensamblar o modificar paso a paso
    public ComboBuilder setBurger(String burger) {
        this.combo.setBurger(burger);
        return this;
    }

    public ComboBuilder setFries(String fries) {
        this.combo.setFries(fries);
        return this;
    }

    public ComboBuilder setDrink(String drink) {
        this.combo.setDrink(drink);
        return this;
    }

    public ComboBuilder setExtra(String extra) {
        this.combo.setExtra(extra);
        return this;
    }

    // Retorna el producto final listo para entregar al cliente
    public FastFoodCombo build() {
        return this.combo;
    }
}

// 3. Clase Principal para probar el Taller
public class Main {
    public static void main(String[] args) {

        // --- ESCENARIO DEL RESTAURANTE ---

        // Paso A: El restaurante define sus "Combos Base" en el menú usando el Builder
        FastFoodCombo comboClasico = new ComboBuilder()
                .setBurger("Hamburguesa de Carne con Queso")
                .setFries("Papas Medianas")
                .setDrink("Gaseosa Cola Mediana")
                .setExtra("Ninguno")
                .build();

        System.out.println("--- MENÚ DEL RESTAURANTE ---");
        System.out.println("Combo Clasico Base: " + comboClasico);
        System.out.println("--------------------------------------------------");

        // Paso B: CASO DE ESTUDIO REAL (El pedido del cliente)
        // Un cliente pide el "Combo Clásico", pero lo quiere personalizar:
        // Desea agrandar las papas y cambiar la gaseosa por un jugo.

        FastFoodCombo pedidoCliente = new ComboBuilder(comboClasico) // 1. Pasamos el Prototipo (se clona)
                .setFries("Papas GRANDES") // 2. Modificamos con el Builder
                .setDrink("Jugo de Manzana") // 3. Modificamos con el Builder
                .build(); // 4. Construimos el pedido final

        System.out.println("--- PEDIDO FINAL DEL CLIENTE ---");
        System.out.println("Combo Personalizado: " + pedidoCliente);

        // Si imprimes el comboClasico de nuevo, verás que sigue intacto en el menú
        // gracias a que modificamos un clon y no el original.
    }
}