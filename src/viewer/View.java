package viewer;

import java.util.Scanner;

public class View {

    private Scanner scanner;

    public View() {
        scanner = new Scanner(System.in);
    }

    /**
     * Muestra un mensaje en consola.
     * 
     * @param message Mensaje a mostrar.
     */
    public void showMessage(String message) {
        System.out.println(message);
    }

    /**
     * Lee una cadena de texto.
     * 
     * @param message Mensaje que se muestra antes de leer.
     * @return Texto ingresado por el usuario.
     */
    public String readString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    /**
     * Lee un número entero.
     * 
     * @param message Mensaje que se muestra antes de leer.
     * @return Entero ingresado.
     */
    public int readInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido. Ingrese un entero: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        return value;
    }

    /**
     * Lee un número decimal.
     * 
     * @param message Mensaje que se muestra antes de leer.
     * @return Decimal ingresado.
     */
    public double readDouble(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido. Ingrese un número: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // limpiar buffer
        return value;
    }

    /**
     * Lee un valor booleano.
     * 
     * @param message Mensaje que se muestra antes de leer.
     * @return true o false.
     */
    public boolean readBoolean(String message) {
        System.out.print(message);
        while (!scanner.hasNextBoolean()) {
            System.out.print("Valor inválido. Ingrese true o false: ");
            scanner.next();
        }
        boolean value = scanner.nextBoolean();
        scanner.nextLine(); // limpiar buffer
        return value;
    }
}