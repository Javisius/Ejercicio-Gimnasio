import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Gimnasio g = new Gimnasio();

        int op;
        do {
            System.out.println("\n=== GIMNASIO ===");
            System.out.println("1) Agregar miembro");
            System.out.println("2) Agregar entrenador");
            System.out.println("3) Agregar rutina");
            System.out.println("4) Asignar entrenador a miembro");
            System.out.println("5) Asignar rutina a miembro");
            System.out.println("6) Reportes");
            System.out.println("0) Salir");
            System.out.print("Opción: ");

            op = leerEntero(sc);

            switch (op) {
                case 1 -> agregarMiembro(sc, g);
                case 2 -> agregarEntrenador(sc, g);
                case 3 -> agregarRutina(sc, g);
                case 4 -> asignarEntrenador(sc, g);
                case 5 -> asignarRutina(sc, g);
                case 6 -> mostrarReportes(g);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (op != 0);

        sc.close();
    }

    // --------- Opciones del menú ---------

    private static void agregarMiembro(Scanner sc, Gimnasio g) {
        System.out.print("Nombre del miembro: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Tipo de membresía: ");
        String membresia = sc.nextLine().trim();

        Miembro m = g.agregarMiembro(nombre, membresia);
        System.out.println("Miembro creado: " + m.resumen());
    }

    private static void agregarEntrenador(Scanner sc, Gimnasio g) {
        System.out.print("Nombre del entrenador: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Especialidad: ");
        String esp = sc.nextLine().trim();

        Entrenador e = g.agregarEntrenador(nombre, esp);
        System.out.println("Entrenador creado: " + e.resumen());
    }

    private static void agregarRutina(Scanner sc, Gimnasio g) {
        System.out.print("Nivel de dificultad (p.ej. Básico/Intermedio/Avanzado): ");
        String nivel = sc.nextLine().trim();
        System.out.print("¿Activa? (s/n): ");
        boolean activa = leerSiNo(sc);

        Rutina r = g.agregarRutina(nivel, activa);
        System.out.println("Rutina creada: " + r.resumen());
    }

    private static void asignarEntrenador(Scanner sc, Gimnasio g) {
        System.out.print("ID del miembro: ");
        int idM = leerEntero(sc);
        System.out.print("ID del entrenador: ");
        int idE = leerEntero(sc);

        boolean ok = g.asignarEntrenadorAMiembro(idM, idE);
        System.out.println(ok ? "Asignación exitosa." : "No se pudo asignar (IDs incorrectos).");
    }

    private static void asignarRutina(Scanner sc, Gimnasio g) {
        System.out.print("ID del miembro: ");
        int idM = leerEntero(sc);
        System.out.print("ID de la rutina: ");
        int idR = leerEntero(sc);

        boolean ok = g.asignarRutinaAMiembro(idM, idR);
        System.out.println(ok ? "Rutina asignada." : "No se pudo asignar (IDs incorrectos).");
    }

    private static void mostrarReportes(Gimnasio g) {
        System.out.println("\n--- REPORTES ---");

        Rutina popular = g.rutinaMasPopular();
        System.out.println("Rutina más popular: " +
                (popular != null ? (popular.getId() + " - " + popular.getNivelDificultad()) : "Ninguna"));

        int activas = g.totalRutinasActivas();
        System.out.println("Total de rutinas activas: " + activas);

        Entrenador top = g.entrenadorConMasAlumnos();
        System.out.println("Entrenador con más alumnos: " +
                (top != null ? (top.getId() + " - " + top.getNombre() + " (" + top.getCantidadAlumnos() + ")")
                             : "Ninguno"));
    }

    // --------- Utilidades simples ---------

    private static int leerEntero(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Número inválido. Intenta de nuevo: ");
            }
        }
    }

    private static boolean leerSiNo(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("s") || s.equals("si") || s.equals("sí")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.print("Responde s/n: ");
        }
    }
}
