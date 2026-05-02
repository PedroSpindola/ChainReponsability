package org.example.ChainResponsability;

import java.util.ArrayList;

public abstract class Funcionario {
    protected ArrayList listaPlanta = new ArrayList();
    private Funcionario funcionarioSuperior;

    public Funcionario getFuncionarioSuperior() {
        return funcionarioSuperior;
    }

    public void setFuncionarioSuperior(Funcionario funcionarioSuperior) {
        this.funcionarioSuperior = funcionarioSuperior;
    }

    public abstract String getDescricaoCargo();

    public String assinarDocumento(Planta planta) {
        if (listaPlanta.contains(planta.getTipoPlanta())) {
            return getDescricaoCargo();
        }
        else {
            if (funcionarioSuperior != null) {
                return funcionarioSuperior.assinarDocumento(planta);
            }
            else
            {
                return "Sem assinatura";
            }
        }
    }
}
