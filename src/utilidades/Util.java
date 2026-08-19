package utilidades;

import java.util.Arrays;

public class Util {
    private static String centrar(String texto, int largo ) {
        int espacios = (largo - texto.length()) / 2;
        String textoCentrado = " ".repeat(espacios) + texto;
        return textoCentrado;
    }

    public static void linea(int largo) {
        IO.println("═".repeat(largo));
    }

    public static void encabezado(String titulo, int largo) {
        linea(largo);
        IO.println(centrar(titulo.toUpperCase(), largo));
        linea(largo);
    }

    public static int leerNumeroEntero(String msj) {
        int numero = 0;
        while (true) {
            try {
                numero = Integer.parseInt(IO.readln(msj + ": "));
                return numero;
            } catch (Exception e) {
                IO.println("Debe escribir un numero entero ok.");
            }
        }
    }

    public static double leerNumeroDecimal(String msj) {
        double numero = 0;
        while (true) {
            try {
                numero = Double.parseDouble(IO.readln(msj + ": "));
                return numero;
            } catch (Exception e) {
                IO.println("Debe escribir un numero ok.");
            }
        }
    }

    public static int calcularSuma(int... numeros) {
        return Arrays.stream(numeros).sum();
    }

    public static String leerTexto(String msj, String aviso) {
        String texto = "";
        while (true) {
            texto = IO.readln(msj + ": ");
            if (!texto.trim().equals("")) {
                return texto.trim();
            } else {
                IO.println(String.format("Debe escribir %s", aviso));
            }
        }
    }
}
