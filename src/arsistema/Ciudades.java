package arsistema;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import utilidades.Util;

public class Ciudades {
    public static void main(String[] args) {
        List<String> ciudades = new ArrayList<>();
        List<String> avisos = List.of(
            "primera",
            "segunda",
            "tercera",
            "cuarta",
            "quinta",
            "sexta"
        );
        String ciudad = "";
        final int nrociudades = 6;
        Util.encabezado("Ingreso de ciudades", 80);
        for (int i = 0; i < nrociudades; i++) {
            ciudad = Util.leerTexto("ingresa la "+ avisos.get(i) +" ciudad", "una ciudad");
            ciudades.add(ciudad);
        }
        Util.encabezado("mostrar la lista de las ciudades", 80);
        ciudades.stream().forEach((ciudade) -> IO.println("la ciudad es "+ ciudade.toUpperCase()));
        
        Util.encabezado("mostrar la lista de las ciudades ascendente", 80);
        ciudades.stream().sorted().forEach((ciudade) -> IO.println("la ciudad es "+ ciudade.toUpperCase()));
        
        Util.encabezado("mostrar la lista de las ciudades descendente", 80);
        ciudades.stream().sorted(Comparator.reverseOrder()).forEach((ciudade) -> IO.println("la ciudad es "+ ciudade.toUpperCase()));
    }
}
