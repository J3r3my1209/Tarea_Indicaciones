import java.util.Scanner;

public class Main_Reina  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Concurso concurso = new Concurso();
        int opcion;

        do {
            System.out.println("\n=== ELECCIÓN REINA DE QUITO ===");
            System.out.println("1. Registrar candidata");
            System.out.println("2. Listar candidatas");
            System.out.println("3. Votar");
            System.out.println("4. Mostrar ganadora");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            try {

                switch (opcion) {

                    case 1:
                        System.out.println("1. Estudiante  2. Profesional");
                        int tipo = sc.nextInt();

                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Distrito: ");
                        String distrito = sc.nextLine();

                        System.out.print("Puntaje jurado (0-100): ");
                        double puntaje = sc.nextDouble();
                        sc.nextLine();

                        if (tipo == 1) {
                            System.out.print("Universidad: ");
                            String uni = sc.nextLine();
                            System.out.print("Carrera: ");
                            String carrera = sc.nextLine();
                            concurso.registrarCandidata(new CandidataEstudiante(id, nombre, edad, distrito, puntaje, uni, carrera));

                        } else {
                            System.out.print("Profesión: ");
                            String profesion = sc.nextLine();
                            System.out.print("Años experiencia: ");
                            int exp = sc.nextInt();
                            sc.nextLine();
                            concurso.registrarCandidata(new CandidataProfesional(id, nombre, edad, distrito, puntaje, profesion, exp));
                        }

                        break;

                    case 2:
                        concurso.listar();
                        break;

                    case 3:
                        System.out.print("ID de candidata: ");
                        int idVote = sc.nextInt();
                        concurso.votar(idVote);
                        System.out.println("Voto registrado.");
                        break;

                    case 4:
                        concurso.mostrarGanadora();
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        break;
                }

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }

        } while (opcion != 5);

        sc.close();
    }
}
