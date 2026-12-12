package br.udesc.ceavi.ppr.projeto.pagamento.abstrato;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;

public interface ProcessadorPagamento {
    // devolve o código de autorização da transação
    String processar(Pedido pedido);
}
