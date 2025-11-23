public class CarreraVehiculos extends Juego {

    private int cantidadAutos;
    private String tipoPista;

    public CarreraVehiculos(String nombre, String desarrollador, int anio,
                            int cantidadAutos, String tipoPista) throws DatoInvalidoException {
        super(nombre, desarrollador, anio);

        if (cantidadAutos <= 0) throw new DatoInvalidoException("La cantidad de autos debe ser positiva");
        if (tipoPista == null || tipoPista.isEmpty()) throw new DatoInvalidoException("Tipo de pista inválido");

        this.cantidadAutos = cantidadAutos;
        this.tipoPista = tipoPista;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Juego de Carreras ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Desarrollador: " + desarrollador);
        System.out.println("Año: " + anio);
        System.out.println("Autos: " + cantidadAutos);
        System.out.println("Tipo de pista: " + tipoPista);
    }
}

