// Los alumnos pueden re-usar una clase con DNI o Legajo del Ejercicio 1
// o puedes proveerles esta:
import java.util.Objects;

public class Asistente {
    private String nombre;
    private int dni;

    public Asistente(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }
    
    @Override
    public String toString() { return nombre + " (DNI: " + dni + ")"; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Asistente asistente = (Asistente) o;
        return dni == asistente.dni;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }
}
