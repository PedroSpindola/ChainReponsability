package org.example.ChainResponsability;

public class FuncionarioJuridico extends Funcionario {
    public FuncionarioJuridico(Funcionario superior) {
        listaPlanta.add(TipoPlantaLegalidade.getInstance());
        setFuncionarioSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Juridico";
    }
}
