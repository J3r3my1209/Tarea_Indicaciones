import java.util.ArrayList;
import java.util.Scanner;

public class Main_Mario {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Juego> lista = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n===== MENÚ DE JUEGOS =====");
            System.out.println("1. Registrar juego de Mario Bros");
            System.out.println("2. Registrar juego de Carrera de Vehículos");
            System.out.println("3. Mostrar todos los juegos");
            System.out.println("4. Buscar por nombre");
            System.out.println("5. Filtrar por tipo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Desarrollador: ");
                        String dev = sc.nextLine();
                        System.out.print("Año: ");
                        int anio = sc.nextInt();
                        System.out.print("Niveles: ");
                        int niveles = sc.nextInt();

                        lista.add(new MarioBros(nombre, dev, anio, niveles));
                        System.out.println("Mario Bros registrado ✓");

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Desarrollador: ");
                        String dev = sc.nextLine();
                        System.out.print("Año: ");
                        int anio = sc.nextInt();
                        System.out.print("Cantidad de autos: ");
                        int autos = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Tipo de pista: ");
                        String pista = sc.nextLine();

                        lista.add(new CarreraVehiculos(nombre, dev, anio, autos, pista));
                        System.out.println("Juego de carreras registrado ✓");

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("\n--- Lista de Juegos ---");
                    for (Juego j : lista) {
                        j.mostrarInfo(); // POLIMORFISMO
                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.print("Nombre a buscar: ");
                    String buscar = sc.nextLine();

                    boolean encontrado = false;

                    for (Juego j : lista) {
                        if (j.getNombre().equalsIgnoreCase(buscar)) {
                            j.mostrarInfo();
                            encontrado = true;
                        }
                    }

                    if (!encontrado)
                        System.out.println("No se encontró el juego.");

                    break;

                case 5:
                    System.out.println("\n1. Mario Bros");
                    System.out.println("2. Carreras");
                    System.out.print("Tipo: ");
                    int tipo = sc.nextInt();

                    for (Juego j : lista) {
                        if (tipo == 1 && j instanceof MarioBros) j.mostrarInfo();
                        if (tipo == 2 && j instanceof CarreraVehiculos) j.mostrarInfo();
                    }
                    break;
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado.");
    }
}
