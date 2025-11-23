public abstract class Juego {
    protected String nombre;
    protected String desarrollador;
    protected int anio;

    public Juego(String nombre, String desarrollador, int anio) throws DatoInvalidoException {
        if (nombre == null || nombre.isEmpty()) throw new DatoInvalidoException("El nombre no puede estar vacío");
        if (anio <= 0) throw new DatoInvalidoException("El año debe ser positivo");

        this.nombre = nombre;
        this.desarrollador = desarrollador;
        this.anio = anio;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void mostrarInfo();
}
