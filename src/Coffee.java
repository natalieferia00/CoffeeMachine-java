// Archivo: Coffee.java
public class Coffee {

    // Atributos protegidos para que las subclases puedan accederlos directamente
    protected String name;
    protected String roast;
    protected int caffeineLevelInMg;
    protected double price;

    // Constructor base
    public Coffee(String name, String roast, double price) {
        this.name = name;
        this.roast = roast.toLowerCase(); // Normalizar a minúsculas para validación
        this.price = price;
        setCaffeineLevel();
    }

    // Método para establecer el nivel de cafeína basado en el tueste
    public void setCaffeineLevel() {
        switch (roast) {
            case "light":
                caffeineLevelInMg = 100; // Valores ajustados
                break;
            case "medium":
                caffeineLevelInMg = 150;
                break;
            case "dark":
                caffeineLevelInMg = 200;
                break;
            default:
                caffeineLevelInMg = 0;
                System.err.println(" Tueste inválido. Cafeína establecida a 0.");
        }
    }

    // Métodos para simular la preparación
    public void grindBeans() {
        System.out.println("\n Moliendo granos para " + name + "...");
    }

    public void brewCoffee() {
        System.out.println(" Extrayendo tu " + roast + " " + name + "...");
    }

    // Método para imprimir la información general del café
    public void printInfo() {
        System.out.println("\n Detalles del Pedido:");
        System.out.println("   Bebida: " + name + " (" + roast + " roast)");
        System.out.println("   Nivel de Cafeína: " + caffeineLevelInMg + " mg");
        System.out.printf("   Precio Base: $%.2f\n", price);
    }
}