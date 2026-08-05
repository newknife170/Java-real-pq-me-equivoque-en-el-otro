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
    public static int leer_num (String msj) {
        int num = 0;
        while (true) {
            try {
                num = Integer.parseInt(IO.readln(msj+": "));
                return num;
            } catch (Exception e) {
                IO.println("Debe de escribir un numero entero...");
            }
        }
    }
    public static float leer_float(String msj) {
        float num = 0f;
        while (true) {
            try {
                num = Float.parseFloat(IO.readln(msj+": "));
                return num;
            } catch (Exception e) {
                IO.println("Debe de escribir un numero...");
            }
        }
    }
    public static int suma(int ...nums) {
        return Arrays.stream(nums).sum();
    }
}
