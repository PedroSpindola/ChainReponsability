package org.example.ChainResponsability;

public class FuncionarioArquiteto extends Funcionario{

    public FuncionarioArquiteto(Funcionario superior) {
        listaPlanta.add(TipoPlantaDesign.getInstance());
        setFuncionarioSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Arquiteto";
    }
}
