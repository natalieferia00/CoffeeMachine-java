import java.util.InputMismatchException;
import java.util.Scanner;

public class CoffeeMachine {

    // (El resto de las clases Coffee, Espresso y Latte deben estar en sus propios archivos)

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        while (true) {
            System.out.println("\n=========================================");
            System.out.println(" ¡Bienvenido a la Máquina de Café POO! ");
            System.out.println("=========================================");
            System.out.println("Selecciona una opción:");
            System.out.println("1. Espresso");
            System.out.println("2. Latte");
            System.out.println("3. Salir");
            System.out.print("Ingresa tu elección (1, 2, o 3): ");

            try {
                int choice = keyboard.nextInt();
                keyboard.nextLine(); // Limpia el buffer después de nextInt()

                switch (choice) {
                    case 1:
                        makeOrderAndPay(keyboard, 1);
                        break;
                    case 2:
                        makeOrderAndPay(keyboard, 2);
                        break;
                    case 3:
                        System.out.println("¡Gracias por usar la Máquina de Café! Vuelve pronto.");
                        keyboard.close();
                        return;
                    default:
                        System.out.println(" Opción inválida. Por favor, ingresa 1, 2 o 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println(" Entrada inválida. Por favor, ingresa solo números.");
                keyboard.nextLine(); // Limpia el buffer si el usuario introduce texto
            }
        }
    }

    // --- NUEVO MÉTODO UNIFICADO PARA GESTIONAR LA ORDEN Y EL PAGO ---
    private static void makeOrderAndPay(Scanner keyboard, int type) {
        Coffee coffeeOrder = null;
        double totalPrice = 0.0;

        if (type == 1) { // Espresso
            coffeeOrder = createEspresso(keyboard);
        } else if (type == 2) { // Latte
            coffeeOrder = createLatte(keyboard);
        }

        if (coffeeOrder != null) {
            // Lógica de Preparación
            coffeeOrder.grindBeans();
            coffeeOrder.brewCoffee();

            // Obtener el precio total (asumiendo que está calculado en el constructor)
            // Usamos una pequeña trampa para acceder al atributo 'price' de la clase base
            totalPrice = coffeeOrder.price;

            // Mostrar la información antes de pagar
            coffeeOrder.printInfo();
            if (coffeeOrder instanceof Espresso) {
                ((Espresso) coffeeOrder).printEspressoDetails();
            } else if (coffeeOrder instanceof Latte) {
                ((Latte) coffeeOrder).printLatteDetails();
            }

            // --- GESTIÓN DE PAGO ---
            handlePayment(keyboard, totalPrice);

        } else {
            System.out.println("No se pudo crear la orden. Inténtalo de nuevo.");
        }
    }

    // --- NUEVO MÉTODO ROBUSTO PARA MANEJAR EL PAGO ---
    private static void handlePayment(Scanner keyboard, double amountDue) {
        System.out.println("\n --- PROCESO DE PAGO ---");
        System.out.printf("   Total a pagar: $%.2f\n", amountDue);
        double amountPaid = 0.0;

        while (amountPaid < amountDue) {
            System.out.print("   Ingresa la cantidad pagada: $");
            try {
                double payment = keyboard.nextDouble();
                keyboard.nextLine(); // Limpia el buffer

                if (payment > 0) {
                    amountPaid += payment;

                    if (amountPaid < amountDue) {
                        System.out.printf("   Falta pagar: $%.2f. Continúa ingresando monedas/billetes.\n", (amountDue - amountPaid));
                    }
                } else {
                    System.out.println(" El pago debe ser una cantidad positiva.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa solo números para el pago.");
                keyboard.nextLine(); // Limpia el buffer
            }
        }

        double change = amountPaid - amountDue;

        if (change > 0.01) { // Usamos 0.01 para manejar posibles imprecisiones de coma flotante
            System.out.printf("\n ¡Pago completado! Tu cambio es: $%.2f\n", change);
            System.out.println("Disfruta tu bebida. ¡Vuelve pronto!");
        } else {
            System.out.println("\n¡Pago exacto! No hay cambio.");
            System.out.println("Disfruta tu bebida. ¡Vuelve pronto!");
        }
    }


    // --- MÉTODOS DE CREACIÓN DE CAFÉ (Refactorizados) ---

    private static Espresso createEspresso(Scanner keyboard) {
        String espressoName = "Espresso";
        double espressoPrice = 2.50;

        String espressoRoast = getValidInput(keyboard, "¿Qué tueste quieres? (light, medium, dark): ", new String[]{"light", "medium", "dark"});
        int numberOfShots = getPositiveInt(keyboard, "¿Cuántas raciones quieres? (número > 0): ");

        return new Espresso(espressoName, espressoRoast, espressoPrice, numberOfShots);
    }

    private static Latte createLatte(Scanner keyboard) {
        String latteName = "Latte";
        double lattePrice = 3.50;

        String latteRoast = getValidInput(keyboard, "¿Qué tueste quieres? (light, medium, dark): ", new String[]{"light", "medium", "dark"});
        String milkType = getValidInput(keyboard, "¿Qué tipo de leche quieres? (whole, skim, almond, oat): ", new String[]{"whole", "skim", "almond", "oat"});
        String syrupWanted = getValidInput(keyboard, " ¿Quieres sirope? (yes/no): ", new String[]{"yes", "no"});

        String syrupFlavor = "no";
        if (syrupWanted.equals("yes")) {
            syrupFlavor = getValidInput(keyboard, " ¿Qué sabor quieres? (vanilla, caramel, hazelnut): ", new String[]{"vanilla", "caramel", "hazelnut"});
        }

        return new Latte(latteName, latteRoast, lattePrice, milkType, syrupFlavor);
    }

    // --- MÉTODOS DE VALIDACIÓN (Sin Cambios) ---

    private static String getValidInput(Scanner keyboard, String prompt, String[] validOptions) {
        // ... (el código de getValidInput permanece igual)
        String input;
        boolean isValid = false;

        do {
            System.out.print(prompt);
            input = keyboard.nextLine().trim().toLowerCase();

            for (String option : validOptions) {
                if (input.equals(option)) {
                    isValid = true;
                    break;
                }
            }

            if (!isValid) {
                System.out.println("Opción no válida. Debes elegir entre: " + String.join(", ", validOptions) + ".");
            }
        } while (!isValid);

        return input;
    }

    private static int getPositiveInt(Scanner keyboard, String prompt) {
        // ... (el código de getPositiveInt permanece igual)
        int value = 0;
        boolean isValid = false;

        do {
            System.out.print(prompt);
            try {
                value = keyboard.nextInt();
                keyboard.nextLine(); // Limpiar buffer

                if (value > 0) {
                    isValid = true;
                } else {
                    System.out.println(" La cantidad debe ser un número positivo.");
                }
            } catch (InputMismatchException e) {
                System.out.println(" Entrada inválida. Por favor, ingresa solo números.");
                keyboard.nextLine(); // Limpiar el buffer
            }
        } while (!isValid);

        return value;
    }
}