import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Dispositivo> lista = new ArrayList<>();

        try {
            lista.add(new Laptop("Dell", "Inspiron 15", 700));
            lista.add(new Telefono("Samsung", "Galaxy A34", 450));
            lista.add(new Laptop("HP", "Pavilion X360", 800));
            lista.add(new Telefono("Apple", "iPhone 13", 1200));

        } catch (DatoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Mostrar todos los dispositivos (polimorfismo)
        System.out.println("\n--- Dispositivos Registrados ---");
        for (Dispositivo d : lista) {
            d.mostrarInfo();
            System.out.println();
        }
    }
}
