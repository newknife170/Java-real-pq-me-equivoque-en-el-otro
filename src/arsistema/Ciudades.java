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
        verciudades(ciudades, "mostrar lista de las ciudades", 80);
        
        var ciudadesasc = ciudades.stream().sorted().toList();
        verciudades(ciudadesasc, "mostrar lista de las ciudades ascendente", 80);
        
        var ciudadesdesc = ciudades.stream().sorted(Comparator.reverseOrder()).toList();
        verciudades(ciudadesdesc, "mostrar lista de las ciudades descendente", 80);
    }
    public static void verciudades(List<String> ciudades, String titulo, int largo) {
        Util.encabezado(titulo, largo);
        ciudades.stream().forEach((ciudade) -> IO.println("la ciudad es "+ ciudade.toUpperCase()));
    }
}
