package domain;

import domain.enums.TipoMembresia;

public class Cliente extends Persona{
    private TipoMembresia tipoMembresia;

    public Cliente(int id, String nombre, int edad, TipoMembresia tipoMembresia) {
        super(id, nombre, edad);
        this.tipoMembresia = tipoMembresia;
    }

    //GETTER:
    public TipoMembresia getTipoMembresia() {
        return tipoMembresia;
    }

    //SETTER:
    public void setTipoMembresia(TipoMembresia tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }
}
