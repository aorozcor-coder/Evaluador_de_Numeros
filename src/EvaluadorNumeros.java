public class EvaluadorNumeros {
    // Cada integrante agrega su método

    public static String parimpar(int numero) {
        if (numero % 2 == 0) {
            System.out.println("El número es par");
        } else {
            System.out.println("El número es impar");
        }
        return "";
    }

    public static String evaluarPositivoNegativo(int numero) {
        if (numero > 0) return numero + " es positivo";
        else if (numero < 0) return numero + " es negativo";
        else return "El numero es cero";
    }


    public static int evaluarMultiplo(int numero) {
        System.out.println("Los primeros 10 múltiplos de " + numero + " son:");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        return numero;
    }
    public static int EvaluarRango(int numero) {
        if (numero >= 0 && numero <= 10) {
            System.out.println("El numero esta entre 0 y 10");
        } else if (numero >= 11 && numero <= 20) {
            System.out.println("El numero esta entre 11 y 20");
        } else if (numero >= 21 && numero <= 30) {
            System.out.println("El numero esta entre 21 y 30");
        } else {
            System.out.println("El numero no esta en el rango");
        }
        return numero;
    }
}




