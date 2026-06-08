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
    }


