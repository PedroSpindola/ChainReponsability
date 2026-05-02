package org.example.ChainResponsability;

public class FuncionarioEngenheiro extends Funcionario {
    public FuncionarioEngenheiro(Funcionario superior) {
        listaPlanta.add(TipoPlantaEstrutura.getInstance());
        setFuncionarioSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Engenheiro";
    }
}
