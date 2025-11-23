public class Laptop extends Dispositivo {

    public Laptop(String marca, String modelo, double precio) throws DatoInvalidoException {
        super(marca, modelo, precio);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Laptop ===");
        super.mostrarInfo();
    }
}
