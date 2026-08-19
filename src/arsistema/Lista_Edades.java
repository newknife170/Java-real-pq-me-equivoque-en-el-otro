package arsistema;

import java.util.List;
import java.util.Set;

import utilidades.Util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;



public class Lista_Edades {
    public static void main(String[] args) {    //con psvm se hace el public static void main...
        //crear lista de edades
        List<Integer> edades = new ArrayList<>(
            List.of(21,35,9,26,24,9,4,89,32,89,3,23,79,14,1,6,86,45,6,42,52,3,6,45,50)
        );
        // cantidad de elementos en lista
        String msj = "la cantidad de edades es "+ edades.size();
        Util.encabezado(msj,80);
        // ver ciertos elementos de la lista
        String msj2 = "la tercera edad es "+ edades.get(2);
        Util.encabezado(msj2,80);
        // get last element on list
        String msj3 = "la ultima edad es "+ edades.getLast();
        Util.encabezado(msj3,80);
        // show all list
        IO.println(edades);
        //show portion of the list
        Util.linea(80);
        IO.println(edades.subList(3,11));
        // agregar edades...
        edades.add(27);
        edades.addAll(List.of(19,34,75,86,31,24,25,4,89));
        String msj5 = "la cantidad de edades es "+ edades.size();
        Util.encabezado(msj5,80);
        IO.println(edades);
        Util.linea(80);
        Set<Integer> edadesUnicas = new HashSet<>(edades);
        IO.println(edadesUnicas);
        Util.linea(80);
        // ordenalas en ascendente/descendente
        Util.encabezado("edades ordenadas de manera ascendente",80);
        var edadesAsc = edades.stream().sorted().toList();
        IO.println("Original: "+ edades);
        IO.println("Ordenada ascendente: "+ edadesAsc);
        
        Util.encabezado("edades ordenadas de manera descendente",80);
        var edadesDesc = edades.stream().sorted(Comparator.reverseOrder()).toList();
        IO.println("Original: "+ edades);
        IO.println("Ordenada descendente: "+ edadesDesc);
        Util.linea(80);
        
        Util.encabezado("mostrar mayores de edad", 80);
        var mayoresEdad = edades.stream().filter((edad) -> edad >= 18).sorted().toList();
        IO.println("Original: "+ edades);
        IO.println("Ordenada por mayores de edad: "+ mayoresEdad);
        Util.linea(80);

        Util.encabezado("mostrar mayores de edad", 80);
        var menoresEdad = edades.stream().filter((edad) -> edad <= 18).sorted().toList(); //toList crea tuplas por asi decirlo
        IO.println("Original: "+ edades);
        IO.println("Ordenada por mayores de edad: "+ menoresEdad);
        Util.linea(80);
    }
}
