package arsistema;
import utilidades.Util;

public class Indice {
    public static void main(String[] args) {
        double peso = 0;
        double altura = 0;
        double imc = 0;
        Util.encabezado("calculadora de cual ES Tu gordurAS Maxima EN eSta hOra o sus siglas del italiano: estasmenso", 150);
        peso = Util.leerNumeroDecimal("introduce tu gordura actualizada en kgs porfa");
        altura = Util.leerNumeroDecimal("introduce tu altura en mts porfa");
        imc = calcular_imc(peso, altura);
        var msj = "tu estasmenso(imc) es de:";
        var msjfinal = String.format("%s %f.2f",msj, imc);
        Util.encabezado(msjfinal, 150);
    }

    public static double calcular_imc(double peso, double altura) {
        return peso / Math.pow(altura, 2);
    }
    
}
