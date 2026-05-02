package org.example.ChainResponsability;

public class FuncionarioFinanceiro extends Funcionario{
    public FuncionarioFinanceiro(Funcionario superior) {
        listaPlanta.add(TipoPlantaOrcamento.getInstance());
        setFuncionarioSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Financeiro";
    }
}
