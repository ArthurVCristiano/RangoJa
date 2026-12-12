package br.udesc.ceavi.ppr.projeto.pagamento.abstrato;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;

public interface ComprovantePagamento {
    String gerar(Pedido pedido, String autorizacao);
}
