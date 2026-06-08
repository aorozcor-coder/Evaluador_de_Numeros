import java.util.Scanner;

public class EvaluadorCli {
    public static void iniciar() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un numero: ");
        int numero = scanner.nextInt();

        // Cada integrante agrega su llamada aquí
        System.out.println(EvaluadorNumeros.parimpar(numero));
        System.out.println(EvaluadorNumeros.evaluarPositivoNegativo(numero));
        System.out.println(EvaluadorNumeros.evaluarMultiplo(numero));
        System.out.println(EvaluadorNumeros.EvaluarRango(numero));
        scanner.close();
    }
}
