public class Atleta extends Participante {

    private String disciplina;

    public Atleta(int id, String nombre, String disciplina) throws DatoInvalidoException {
        super(id, nombre);
        setDisciplina(disciplina);
    }

    public void setDisciplina(String disciplina) throws DatoInvalidoException {
        if (disciplina == null || disciplina.trim().isEmpty())
            throw new DatoInvalidoException("La disciplina no puede estar vacía.");
        this.disciplina = disciplina;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("---- Atleta ----");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Disciplina: " + disciplina);
        System.out.println();
    }
}
