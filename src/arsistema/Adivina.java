package arsistema;

import utilidades.Util;
import java.util.Random;

public class Adivina {
    public static void main(String[] args) {
        Random random = new Random();

        // Definir variables
        int secreto = random.nextInt(20) + 1;
        int numero = 0;
        String alias = "";


        Util.encabezado("juego de adivina el numero", 50);
        alias = Util.leerTexto("Ingresa tu alias", "alias");
        //IO.println("Alias es " + alias);
        Util.linea(50);
        jugar(secreto, numero, alias);

    }

    private static void jugar(int secreto, int numero, String alias) {
        String msj = "";
        alias = alias.toUpperCase();
        int intentos = 1;

        while (numero != secreto) {
            if (intentos == 4) {
                msj = "perdiste el numero secreto era el";
                Util.linea(50);
                IO.println(String.format("%s, %s %d", alias, msj, secreto));
                Util.linea(50);
                break;
            }

            numero = Util.leerNumeroEntero("Ingresa tu numero");
            intentos++;
            
            if (numero < secreto) {
               msj = "tu numero es menor que el secreto ok.";
               IO.println(String.format("%s, %s", alias, msj)); 
            } else if (numero > secreto) {
                msj = "tu numero es mayor que el secreto ok.";
                IO.println(String.format("%s, %s", alias, msj));
            } else {
                Util.linea(50);
                msj = "felicitaciones ganaste";
                IO.println(String.format("%s, %s", alias, msj));
                Util.linea(50);
            }
        }
    }
}
