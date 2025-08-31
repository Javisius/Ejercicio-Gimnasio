import java.util.ArrayList;

public class Gimnasio {
    // Listas dinámicas
    private ArrayList<Miembro> miembros;
    private ArrayList<Entrenador> entrenadores;
    private ArrayList<Rutina> rutinas;

    // Contadores de IDs automáticos
    private int siguienteIdMiembro = 1;
    private int siguienteIdEntrenador = 1;
    private int siguienteIdRutina = 1;

    // Constructor
    public Gimnasio() {
        miembros = new ArrayList<>();
        entrenadores = new ArrayList<>();
        rutinas = new ArrayList<>();
    }

    // ------------------ ALTAS ------------------

    public Miembro agregarMiembro(String nombre, String membresia) {
        Miembro m = new Miembro(siguienteIdMiembro++, nombre, membresia);
        miembros.add(m);
        return m;
    }

    public Entrenador agregarEntrenador(String nombre, String especialidad) {
        Entrenador e = new Entrenador(siguienteIdEntrenador++, nombre, especialidad);
        entrenadores.add(e);
        return e;
    }

    public Rutina agregarRutina(String nivel, boolean activa) {
        Rutina r = new Rutina(siguienteIdRutina++, nivel, activa);
        rutinas.add(r);
        return r;
    }

    // ------------------ ASIGNACIONES ------------------

    public boolean asignarEntrenadorAMiembro(int idMiembro, int idEntrenador) {
        Miembro m = buscarMiembro(idMiembro);
        Entrenador e = buscarEntrenador(idEntrenador);
        if (m != null && e != null) {
            m.setEntrenador(e);
            e.agregarMiembro(m);
            return true;
        }
        return false;
    }

    public boolean asignarRutinaAMiembro(int idMiembro, int idRutina) {
        Miembro m = buscarMiembro(idMiembro);
        Rutina r = buscarRutina(idRutina);
        if (m != null && r != null) {
            m.agregarRutina(r);
            return true;
        }
        return false;
    }

    // ------------------ REPORTES ------------------

    public Rutina rutinaMasPopular() {
        Rutina masPopular = null;
        int max = -1;
        for (Rutina r : rutinas) {
            int count = 0;
            for (Miembro m : miembros) {
                if (m.getRutinas().contains(r)) {
                    count++;
                }
            }
            if (count > max) {
                max = count;
                masPopular = r;
            }
        }
        return masPopular;
    }

    public int totalRutinasActivas() {
        int c = 0;
        for (Rutina r : rutinas) {
            if (r.isActiva()) {
                c++;
            }
        }
        return c;
    }

    public Entrenador entrenadorConMasAlumnos() {
        Entrenador mejor = null;
        int max = -1;
        for (Entrenador e : entrenadores) {
            if (e.getCantidadAlumnos() > max) {
                max = e.getCantidadAlumnos();
                mejor = e;
            }
        }
        return mejor;
    }

    // ------------------ BÚSQUEDAS ------------------

    private Miembro buscarMiembro(int id) {
        for (Miembro m : miembros) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    private Entrenador buscarEntrenador(int id) {
        for (Entrenador e : entrenadores) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    private Rutina buscarRutina(int id) {
        for (Rutina r : rutinas) {
            if (r.getId() == id) return r;
        }
        return null;
    }
}
