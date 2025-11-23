public class Equipo extends Participante {

    private int numeroIntegrantes;

    public Equipo(int id, String nombre, int integrantes) throws DatoInvalidoException {
        super(id, nombre);
        setNumeroIntegrantes(integrantes);
    }

    public void setNumeroIntegrantes(int n) throws DatoInvalidoException {
        if (n <= 0) throw new DatoInvalidoException("El equipo debe tener al menos 1 integrante.");
        this.numeroIntegrantes = n;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("---- Equipo ----");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Integrantes: " + numeroIntegrantes);
        System.out.println();
    }
}
