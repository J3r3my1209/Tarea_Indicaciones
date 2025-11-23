public class MarioBros extends Juego {

    private int numeroNiveles;

    public MarioBros(String nombre, String desarrollador, int anio, int numeroNiveles)
            throws DatoInvalidoException {
        super(nombre, desarrollador, anio);

        if (numeroNiveles <= 0) throw new DatoInvalidoException("El número de niveles debe ser positivo");

        this.numeroNiveles = numeroNiveles;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Juego Mario Bros ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Desarrollador: " + desarrollador);
        System.out.println("Año: " + anio);
        System.out.println("Niveles: " + numeroNiveles);
    }
}
