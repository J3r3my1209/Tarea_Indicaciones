public class CandidataEstudiante extends Candidata {

    private String universidad;
    private String carrera;

    public CandidataEstudiante(int id, String nombre, int edad, String distrito, double puntajeJurado,
                               String universidad, String carrera)
            throws DatoInvalidoException {

        super(id, nombre, edad, distrito, puntajeJurado);

        if (universidad.trim().isEmpty())
            throw new DatoInvalidoException("Universidad no válida.");

        if (carrera.trim().isEmpty())
            throw new DatoInvalidoException("Carrera no válida.");

        this.universidad = universidad;
        this.carrera = carrera;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("=== Candidata Estudiante ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Distrito: " + distrito);
        System.out.println("Universidad: " + universidad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Puntaje Jurado: " + puntajeJurado);
        System.out.println();
    }
}
