package org.example.ChainResponsability;

public class TipoPlantaOrcamento extends TipoPlanta{

    private static TipoPlantaOrcamento instance = new TipoPlantaOrcamento();

    private TipoPlantaOrcamento(){};

    public static TipoPlantaOrcamento getInstance(){
        return instance;
    }
}
