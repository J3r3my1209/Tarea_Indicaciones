import java.util.Scanner;

public class Main_Olimpiada {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Olimpiada ol = new Olimpiada("Olimpiadas Nacionales");
            Evento atletismo = new Evento("Atletismo");
            Evento natacion = new Evento("Natación");

            // Registrar participantes
            atletismo.agregarParticipante(new Atleta(1, "Carlos López", "100m"));
            atletismo.agregarParticipante(new Atleta(2, "María Torres", "Salto largo"));

            natacion.agregarParticipante(new Equipo(3, "Equipo Delfines", 4));

            // Agregar eventos a la olimpiada
            ol.agregarEvento(atletismo);
            ol.agregarEvento(natacion);

            // Mostrar todo
            ol.mostrarEventos();

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        sc.close();
    }
}
