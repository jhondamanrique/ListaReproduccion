import java.util.Scanner;

public class Validaciones {

    public int validarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Ingrese una opcion valida (numero entero).");
            sc.nextLine();
        }
        int numero = sc.nextInt();
        sc.nextLine(); // LIMPIAR BUFFER
        return numero;
    }

    public int validarRango(int n1, int n2, int opt, Scanner sc) {
        while (opt < n1 || opt > n2) {
            System.out.println("Ingrese un numero entre " + n1 + " y " + n2);
            opt = validarEntero(sc);
        }
        return opt;
    }
}