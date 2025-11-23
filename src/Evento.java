import java.util.ArrayList;

public class Evento {

    private String nombreEvento;
    private ArrayList<Participante> participantes;

    public Evento(String nombreEvento) throws DatoInvalidoException {
        setNombreEvento(nombreEvento);
        participantes = new ArrayList<>();
    }

    public void setNombreEvento(String n) throws DatoInvalidoException {
        if (n == null || n.trim().isEmpty())
            throw new DatoInvalidoException("El nombre del evento no puede estar vacío.");
        this.nombreEvento = n;
    }

    public void agregarParticipante(Participante p) {
        participantes.add(p);
    }

    public void mostrarParticipantes() {
        System.out.println("=== Participantes del evento: " + nombreEvento + " ===");
        for (Participante p : participantes) {
            p.mostrarInfo();  // POLIMORFISMO
        }
    }
}
