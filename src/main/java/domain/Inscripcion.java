package domain;

import domain.enums.Estado;

import java.time.LocalDateTime;

public class Inscripcion {
    private int id;
    private LocalDateTime fecha;
    private Cliente cliente;
    private Leccion leccion;
    private Estado estado;

    public Inscripcion(int id, LocalDateTime fecha, Cliente cliente, Leccion leccion, Estado estado) {
        this.id = id;
        this.fecha = fecha;
        this.cliente = cliente;
        this.leccion = leccion;
        this.estado = estado;
    }

    //GETTERS:
    public int getId() {
        return id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Leccion getLeccion() {
        return leccion;
    }

    public Estado getEstado() {
        return estado;
    }


    //SETTERS:
    public void setId(int id) {
        this.id = id;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setLeccion(Leccion leccion) {
        this.leccion = leccion;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
