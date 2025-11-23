public abstract class Candidata {

    protected int id;
    protected String nombre;
    protected int edad;
    protected String distrito;
    protected double puntajeJurado;

    public Candidata(int id, String nombre, int edad, String distrito, double puntajeJurado)
            throws DatoInvalidoException {

        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setDistrito(distrito);
        setPuntajeJurado(puntajeJurado);
    }

    public void setId(int id) throws DatoInvalidoException {
        if (id <= 0) throw new DatoInvalidoException("ID inválido.");
        this.id = id;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty())
            throw new DatoInvalidoException("Nombre no válido.");
        this.nombre = nombre;
    }

    public void setEdad(int edad) throws DatoInvalidoException {
        if (edad < 16) throw new DatoInvalidoException("Edad mínima: 16 años.");
        this.edad = edad;
    }

    public void setDistrito(String distrito) throws DatoInvalidoException {
        if (distrito == null || distrito.trim().isEmpty())
            throw new DatoInvalidoException("Distrito inválido.");
        this.distrito = distrito;
    }

    public void setPuntajeJurado(double p) throws DatoInvalidoException {
        if (p < 0 || p > 100)
            throw new DatoInvalidoException("Puntaje de jurado debe ser 0–100.");
        this.puntajeJurado = p;
    }

    public int getId() { return id; }

    public double getPuntajeJurado() { return puntajeJurado; }

    public abstract void mostrarDetalles();
}
