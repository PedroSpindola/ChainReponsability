package org.example.ChainResponsability;

public class TipoPlantaDesign extends TipoPlanta {

    private static TipoPlantaDesign instance = new TipoPlantaDesign();

    private TipoPlantaDesign(){};

    public static TipoPlantaDesign getInstance(){
        return instance;
    }
}
