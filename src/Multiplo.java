import java.util.Scanner;

public class Multiplo {

    public static void evaluarMultiplo() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Evaluador de múltiplos ===");

        System.out.print("Ingrese el primer número: ");
        int numero1 = scanner.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int numero2 = scanner.nextInt();

        if (numero2 == 0) {
            System.out.println("No se puede determinar si es múltiplo porque no se puede dividir entre cero.");
        } else if (numero1 % numero2 == 0) {
            System.out.println(numero1 + " es múltiplo de " + numero2);
        } else {
            System.out.println(numero1 + " no es múltiplo de " + numero2);
        }
    }
}