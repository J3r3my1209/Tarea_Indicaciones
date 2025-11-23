public class Telefono extends Dispositivo {

    public Telefono(String marca, String modelo, double precio) throws DatoInvalidoException {
        super(marca, modelo, precio);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Teléfono ===");
        super.mostrarInfo();
    }
}
