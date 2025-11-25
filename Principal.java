public class Principal {
    public static void main(String[] args) {
        
    RegistroAsistencia registro = new RegistroAsistencia();

    Asistente A = new Asistente("Javi", 123);
    Asistente B = new Asistente("Jime", 456);
    Asistente C = new Asistente("Nico", 789);

    registro.registrarLlegada(A);
    registro.registrarLlegada(B);
    registro.registrarLlegada(C);
    registro.registrarLlegada(C);

    registro.mostrarLista();

    registro.getCantidadAsistentesUnicos();


    }

}
