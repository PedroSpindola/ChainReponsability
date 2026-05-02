package org.example.ChainResponsability;

public class TipoPlantaConstrucao extends TipoPlanta {

    private static TipoPlantaConstrucao instance = new TipoPlantaConstrucao();

    private TipoPlantaConstrucao(){}

    public static TipoPlantaConstrucao getInstance() {
        return instance;
    }
}
