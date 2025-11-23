import java.util.*;

public class Concurso {

    private ArrayList<Candidata> candidatas;
    private ArrayList<Voto> votos;

    public Concurso() {
        candidatas = new ArrayList<>();
        votos = new ArrayList<>();
    }

    public void registrarCandidata(Candidata c) {
        candidatas.add(c);
        System.out.println("Candidata registrada correctamente.\n");
    }

    public void listar() {
        if (candidatas.isEmpty()) {
            System.out.println("No hay candidatas registradas.");
            return;
        }
        for (Candidata c : candidatas) c.mostrarDetalles();
    }

    public Candidata buscarPorId(int id) {
        for (Candidata c : candidatas)
            if (c.getId() == id)
                return c;
        return null;
    }

    public void votar(int idCandidata) throws DatoInvalidoException {
        if (buscarPorId(idCandidata) == null)
            throw new DatoInvalidoException("No existe candidata con ese ID.");
        votos.add(new Voto(idCandidata));
    }

    public HashMap<Integer, Integer> contarVotos() {
        HashMap<Integer, Integer> conteo = new HashMap<>();
        for (Voto v : votos) {
            conteo.put(v.getIdCandidata(), conteo.getOrDefault(v.getIdCandidata(), 0) + 1);
        }
        return conteo;
    }

    public void mostrarGanadora() {
        var conteo = contarVotos();

        if (conteo.isEmpty()) {
            System.out.println("No hay votos registrados.");
            return;
        }

        int maxVotos = 0;
        ArrayList<Candidata> ganadoras = new ArrayList<>();

        for (Candidata c : candidatas) {
            int votosC = conteo.getOrDefault(c.getId(), 0);

            if (votosC > maxVotos) {
                ganadoras.clear();
                ganadoras.add(c);
                maxVotos = votosC;
            } else if (votosC == maxVotos) {
                ganadoras.add(c);
            }
        }

        // Desempate por puntaje del jurado
        if (ganadoras.size() > 1) {
            ganadoras.sort((a, b) -> Double.compare(b.getPuntajeJurado(), a.getPuntajeJurado()));
        }

        System.out.println("\n🏆 GANADORA 🏆");
        ganadoras.get(0).mostrarDetalles();
    }
}
