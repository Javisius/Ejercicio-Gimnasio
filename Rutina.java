import java.util.ArrayList;

public class Rutina {
    // Atributos
    private int id;
    private String nivelDificultad;
    private boolean activa;
    private ArrayList<String> ejercicios; // lista de ejercicios simples por nombre

    // Constructor
    public Rutina(int id, String nivelDificultad, boolean activa) {
        this.id = id;
        this.nivelDificultad = nivelDificultad;
        this.activa = activa;
        this.ejercicios = new ArrayList<>();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }

    public boolean isActiva() {
        return activa;
    }

    // Setters
    public void setNivelDificultad(String nivelDificultad) {
        this.nivelDificultad = nivelDificultad;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    // Agregar ejercicio
    public void agregarEjercicio(String ejercicio) {
        ejercicios.add(ejercicio);
    }

    // Obtener lista de ejercicios
    public ArrayList<String> getEjercicios() {
        return ejercicios;
    }

    // Resumen de la rutina
    public String resumen() {
        return "Rutina ID: " + id +
               ", Nivel: " + nivelDificultad +
               ", Activa: " + (activa ? "Sí" : "No") +
               ", Ejercicios: " + ejercicios.size();
    }
}
