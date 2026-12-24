package domain;

public class Entrenador extends Persona {
    private String especialidad;

    public Entrenador (int id, String nombre, int edad, String especialidad) {
        super(id, nombre, edad);
        this.especialidad = especialidad;
    }


    //GETTER:
    public String getEspecialidad() {
        return especialidad;
    }


    //SETTER:
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
