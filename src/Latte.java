// Archivo: Latte.java
class Latte extends Coffee {
    private String milkType;
    private String syrupFlavor;

    // Constructor
    public Latte(String name, String roast, double price, String milkType, String syrupFlavor) {
        super(name, roast, price);
        this.milkType = milkType.toLowerCase(); // Normalizar
        this.syrupFlavor = syrupFlavor.toLowerCase();

        // Ajustar el precio si se agrega sirope
        if (!this.syrupFlavor.equals("no")) {
            this.price += 0.50; // Cargo extra por sirope
        }
    }

    // Método para añadir el ingrediente especial
    @Override
    public void brewCoffee() {
        super.brewCoffee();
        System.out.println("Calentando y espumando leche (" + milkType + ")...");
        if (!syrupFlavor.equals("no")) {
            System.out.println(" Añadiendo sirope de " + syrupFlavor + ".");
        }
    }

    // Implementa el TODO 24: Método para imprimir detalles específicos de Latte
    public void printLatteDetails() {
        System.out.println("   Tipo de Leche: " + milkType);
        System.out.println("   Sirope: " + (syrupFlavor.equals("no") ? "No" : syrupFlavor));
        System.out.printf("   Precio Total: $%.2f\n", this.price);
        System.out.println("------------------------------------------");
    }
}