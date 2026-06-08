public class EvaluadorNumeros {
    // Cada integrante agrega su metodo aquí
    public static String evaluarPositivoNegativo(int numero) {
        if (numero > 0) return numero + " es positivo";
        else if (numero < 0) return numero + " es negativo";
        else return "El numero es cero";
    }
}
