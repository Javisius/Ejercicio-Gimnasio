import java.util.ArrayList;

public class Entrenador {
    // Atributos
    private int id;
    private String nombre;
    private String especialidad;
    private ArrayList<Miembro> miembrosAsignados; // Lista de alumnos

    // Constructor
    public Entrenador(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.miembrosAsignados = new ArrayList<>();
    }

    // Métodos básicos (getters y setters)
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    // Asignar miembro al entrenador
    public void agregarMiembro(Miembro miembro) {
        miembrosAsignados.add(miembro);
    }

    // Obtener lista de miembros
    public ArrayList<Miembro> getMiembrosAsignados() {
        return miembrosAsignados;
    }

    // Cantidad de alumnos
    public int getCantidadAlumnos() {
        return miembrosAsignados.size();
    }

    // Resumen del entrenador
    public String resumen() {
        return "Entrenador ID: " + id + ", Nombre: " + nombre +
               ", Especialidad: " + especialidad +
               ", Alumnos: " + getCantidadAlumnos();
    }
}
