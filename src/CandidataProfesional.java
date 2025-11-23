public class CandidataProfesional extends Candidata {

    private String profesion;
    private int aniosExperiencia;

    public CandidataProfesional(int id, String nombre, int edad, String distrito, double puntajeJurado,
                                String profesion, int aniosExperiencia)
            throws DatoInvalidoException {

        super(id, nombre, edad, distrito, puntajeJurado);

        if (profesion.trim().isEmpty())
            throw new DatoInvalidoException("Profesión inválida.");
        if (aniosExperiencia < 0)
            throw new DatoInvalidoException("Años de experiencia inválidos.");

        this.profesion = profesion;
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("=== Candidata Profesional ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Distrito: " + distrito);
        System.out.println("Profesión: " + profesion);
        System.out.println("Experiencia: " + aniosExperiencia + " años");
        System.out.println("Puntaje Jurado: " + puntajeJurado);
        System.out.println();
    }
}
