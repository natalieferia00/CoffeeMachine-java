// Archivo: Espresso.java
class Espresso extends Coffee {
    private int numberOfShots;

    // Constructor
    public Espresso(String name, String roast, double price, int numberOfShots) {
        super(name, roast, price);
        this.numberOfShots = numberOfShots;
        // Ajustar el precio base por el número de shots
        this.price = price * numberOfShots;
    }

    // Implementa el TODO 12: Método para imprimir detalles específicos de Espresso
    public void printEspressoDetails() {
        System.out.println("   Shots/Servings: " + numberOfShots);
        System.out.printf("   Precio Total: $%.2f\n", this.price);
        System.out.println("------------------------------------------");
    }
}