package utilidades;

public record Alumno(
    String cedula,
    String nombre,
    String apellido,
    int edad,
    double altura,
    boolean sexo,
    int turno
) {
    public String nombreCompleto() {
        return nombre.toUpperCase() + " " + apellido.toUpperCase();
    }

    public String obtenerSexo() {
        if (sexo) {
            return "Femenino";
        } else {
            return "Masculino";
        }
    }

    public String obtenerSexo2 () {
        return sexo ? "Mujer" : "Hombre";
    }

    public String obtenerTurno() {
        return switch (turno) {
            case 1 -> "Mañana";
            case 2 -> "Tarde";
            case 3 -> "Noche";
            default -> "No tiene";
        };
    }
}
