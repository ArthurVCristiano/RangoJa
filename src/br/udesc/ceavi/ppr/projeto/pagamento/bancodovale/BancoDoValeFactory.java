package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ComprovantePagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.FabricaPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ServicoAntifraude;

public class BancoDoValeFactory implements FabricaPagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new BancoDoValeProcessador();
    }

    @Override
    public ComprovantePagamento criarComprovante() {
        return new BancoDoValeComprovante();
    }

    @Override
    public ServicoAntifraude criarAntifraude() {
        return new BancoDoValeAntifraude();
    }
}