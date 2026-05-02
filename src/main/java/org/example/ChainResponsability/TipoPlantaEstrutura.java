package org.example.ChainResponsability;

public class TipoPlantaEstrutura extends TipoPlanta {

    private static TipoPlantaEstrutura instance = new TipoPlantaEstrutura();

    private TipoPlantaEstrutura(){};

    public static TipoPlantaEstrutura getInstance(){
        return instance;
    }
}
