package arsistema;

import utilidades.Alumno;
import utilidades.Util;

public class Registro {
    public static void main(String[] args) {
        Alumno alumno = new Alumno(
            "26.144.753",
            "mariana",
            "perez",
            23,
            1.75,
            true,
            1
        );

        //IO.println(alumno.nombre());
        //IO.println(alumno.apellido());
        //IO.println(alumno.nombreCompleto());

        verDatosAlumno(alumno);
    }

    private static void verDatosAlumno(Alumno alumno) {
        Util.encabezado("mostrar datos del alumno", 50);
        IO.println("Cédula: " + alumno.cedula());
        IO.println("Nombre completo: " + alumno.nombreCompleto());
        IO.println(String.format("Edad: %d años", alumno.edad()));
        IO.println(String.format("Altura: %.2f metros", alumno.altura()));
        IO.println("Sexo: " + alumno.obtenerSexo2());
        IO.println("Turno: " + alumno.obtenerTurno());
        Util.linea(50);
    }
}
