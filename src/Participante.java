public abstract class Participante {

    protected int id;
    protected String nombre;

    public Participante(int id, String nombre) throws DatoInvalidoException {
        setId(id);
        setNombre(nombre);
    }

    public void setId(int id) throws DatoInvalidoException {
        if (id <= 0) throw new DatoInvalidoException("El ID debe ser positivo.");
        this.id = id;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty())
            throw new DatoInvalidoException("El nombre no puede estar vacío.");
        this.nombre = nombre;
    }

    public int getId() { return id; }

    public String getNombre() { return nombre; }

    public abstract void mostrarInfo();
}
