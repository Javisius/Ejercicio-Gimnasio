import java.util.ArrayList;

public class Miembro {
    // Atributos
    private int id;
    private String nombre;
    private String membresia;
    private ArrayList<Rutina> rutinas;   // Lista de rutinas asignadas
    private Entrenador entrenador;       // Referencia al entrenador

    // Constructor
    public Miembro(int id, String nombre, String membresia) {
        this.id = id;
        this.nombre = nombre;
        this.membresia = membresia;
        this.rutinas = new ArrayList<>();
        this.entrenador = null; // al inicio sin entrenador
    }

    // Métodos básicos (getters y setters)
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMembresia() {
        return membresia;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    // Asignar entrenador
    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    // Agregar rutina
    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }

    // Obtener rutinas
    public ArrayList<Rutina> getRutinas() {
        return rutinas;
    }

    // Resumen del miembro
    public String resumen() {
        return "Miembro ID: " + id + ", Nombre: " + nombre + ", Membresía: " + membresia;
    }
}
