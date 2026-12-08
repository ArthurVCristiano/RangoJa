package br.udesc.ceavi.ppr.projeto.pagamento.abstrato;

public interface FabricaPagamento {
    ProcessadorPagamento criarProcessador();

    ComprovantePagamento criarComprovante();

    ServicoAntifraude criarAntifraude();
}