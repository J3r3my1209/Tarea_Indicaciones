import java.util.ArrayList;

public class Olimpiada {

    private String nombre;
    private ArrayList<Evento> eventos;

    public Olimpiada(String nombre) throws DatoInvalidoException {
        setNombre(nombre);
        eventos = new ArrayList<>();
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty())
            throw new DatoInvalidoException("El nombre de la olimpiada no puede estar vacío.");
        this.nombre = nombre;
    }

    public void agregarEvento(Evento e) {
        eventos.add(e);
    }

    public void mostrarEventos() {
        System.out.println("=== Eventos de la Olimpiada: " + nombre + " ===");
        for (Evento e : eventos) {
            e.mostrarParticipantes();
        }
    }
}
