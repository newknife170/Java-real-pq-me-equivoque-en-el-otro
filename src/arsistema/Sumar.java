package arsistema;
import utilidades.Util;

public class Sumar {
    public static void main(String[] args) throws Exception {
        //declarar variables
        int numero1 = 3;
        int numero2 = 7;
        int numero3 = 7;
        int numero4 = 7;
        int resultado = 0;
        Util.encabezado("sumar numeros", 36);
        numero1 = Util.leerNumeroEntero("porfavor ingresa un numero entero");
        numero2 = Util.leerNumeroEntero("porfavor ingresa otro numero entero");
        numero3 = Util.leerNumeroEntero("porfavor ingresa otro numero entero");
        numero4 = Util.leerNumeroEntero("porfavor ingresa otro numero entero");
        resultado = Util.calcularSuma(numero1, numero2, numero3, numero4);
        Util.linea(36);
        IO.println("El resultado es: "+resultado);
        Util.linea(36);
    }
}
