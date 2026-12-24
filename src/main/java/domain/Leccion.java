package domain;

import domain.enums.NivelDificultad;

import java.time.LocalDateTime;

public class Leccion {
    private int id;
    private String nombre;
    private LocalDateTime fecha;
    private NivelDificultad nivelDificultad;
    private Entrenador entrenador;

    public Leccion(int id, String nombre, LocalDateTime fecha, NivelDificultad nivelDificultad, Entrenador entrenador) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.nivelDificultad = nivelDificultad;
        this.entrenador = entrenador;
    }

    //GETTERS:

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public NivelDificultad getNivelDificultad() {
        return nivelDificultad;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    //SETTERS:

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public void setNivelDificultad(NivelDificultad nivelDificultad) {
        this.nivelDificultad = nivelDificultad;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }
}


