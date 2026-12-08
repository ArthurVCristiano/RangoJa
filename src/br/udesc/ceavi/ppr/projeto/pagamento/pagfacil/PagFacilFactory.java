package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ComprovantePagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.FabricaPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ServicoAntifraude;

public class PagFacilFactory implements FabricaPagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new PagFacilProcessador();
    }

    @Override
    public ComprovantePagamento criarComprovante() {
        return new PagFacilComprovante();
    }

    @Override
    public ServicoAntifraude criarAntifraude() {
        return new PagFacilAntifraude();
    }
}