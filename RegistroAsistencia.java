import java.util.HashSet;
import java.util.Set;

public class RegistroAsistencia {
    //private List<Asistente> asistentes = new ArrayList<>();
    private Set<Asistente> asistentes = new HashSet<>();

    public RegistroAsistencia ( ) {
    }

    public void registrarLlegada (Asistente a) {
        asistentes.add(a);
    }

    public void mostrarLista () {
        for (Asistente a : asistentes) {
            System.out.println(a);
        }
    }

    public int getCantidadAsistentesUnicos() {
        int total = 0;
        for (Asistente a : asistentes) {
            if (asistentes.contains(a)) {
                total ++;
                asistentes.remove(a);
            }
        }
        return total;
    }

}
