import java.util.Scanner;

public class MenuConcurso {
    private ConcursoManager manager;

    public MenuConcurso() {
        manager = new ConcursoManager();
    }

    public void mostrarMenu() {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n--- Concurso de Programación ---");
            System.out.println("1. Agregar participante");
            System.out.println("2. Visualizar matrícula y categoría");
            System.out.println("3. Visualizar estadísticas");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch(opcion) {
                case 1:
                    agregarParticipante(sc);
                    break;
                case 2:
                    manager.mostrarParticipantes();
                    break;
                case 3:
                    manager.mostrarEstadisticas();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while(opcion != 4);
    }

    private void agregarParticipante(Scanner sc) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();
        sc.nextLine();
        if (manager.matriculaExiste(matricula)) {
            System.out.println("Error: La matrícula ya existe. No se puede agregar el participante.");
            return;
        }
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Categoría:");
        System.out.println("1. Principiante");
        System.out.println("2. Intermedio");
        System.out.println("3. Avanzado");
        System.out.print("Selecciona una opción (1-3): ");
        int catOpcion = sc.nextInt();
        sc.nextLine();
        String categoria;
        switch (catOpcion) {
            case 1:
                categoria = "Principiante";
                break;
            case 2:
                categoria = "Intermedio";
                break;
            case 3:
                categoria = "Avanzado";
                break;
            default:
                System.out.println("Opción de categoría inválida. Participante no agregado.");
                return;
        }
        manager.agregarParticipante(nombre, matricula, edad, categoria);
        System.out.println("Participante agregado correctamente.");
    }
}
