package org.example.ChainResponsability;

public class TipoPlantaLegalidade extends TipoPlanta{

    private static TipoPlantaLegalidade instance = new TipoPlantaLegalidade();

    private TipoPlantaLegalidade(){};

    public static TipoPlantaLegalidade getInstance(){
        return instance;
    }
}
