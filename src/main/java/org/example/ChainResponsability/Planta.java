package org.example.ChainResponsability;

public class Planta {

    private TipoPlanta tipoPlanta;

    public Planta(TipoPlanta tipoDocumento) {
        this.tipoPlanta = tipoDocumento;
    }

    public TipoPlanta getTipoPlanta() {
        return tipoPlanta;
    }

    public void setTipoPlanta(TipoPlanta tipoPlanta) {
        this.tipoPlanta = tipoPlanta;
    }
}
