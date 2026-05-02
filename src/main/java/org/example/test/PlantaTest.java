package org.example.test;

import org.example.ChainResponsability.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlantaTest {

    FuncionarioEngenheiro engenheiro;
    FuncionarioArquiteto arquiteto;
    FuncionarioFinanceiro financeiro;
    FuncionarioJuridico juridico;

    @BeforeEach
    public void setUp(){
        engenheiro = new FuncionarioEngenheiro(null);
        arquiteto = new FuncionarioArquiteto(engenheiro);
        juridico = new FuncionarioJuridico(arquiteto);
        financeiro = new FuncionarioFinanceiro(juridico);
    }

    @Test
    public void deveRetornarAssinaturaOrcamento(){
        assertEquals("Financeiro", financeiro.assinarDocumento(new Planta(TipoPlantaOrcamento.getInstance())));
    }
    @Test
    public void deveRetornarAssinaturaJuridico(){
        assertEquals("Juridico", financeiro.assinarDocumento(new Planta(TipoPlantaLegalidade.getInstance())));
    }
    @Test
    public void deveRetornarAssinaturaArquiteto(){
        assertEquals("Arquiteto", financeiro.assinarDocumento(new Planta(TipoPlantaDesign.getInstance())));
    }
    @Test
    public void deveRetornarAssinaturaEngenheiro(){
        assertEquals("Engenheiro", financeiro.assinarDocumento(new Planta(TipoPlantaEstrutura.getInstance())));
    }
    @Test
    public void deveRetornarSemAssunaturaEngenheiro(){
        assertEquals("Sem assinatura", financeiro.assinarDocumento(new Planta(TipoPlantaConstrucao.getInstance())));
    }
}
