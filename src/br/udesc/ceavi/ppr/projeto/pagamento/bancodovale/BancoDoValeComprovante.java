package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ComprovantePagamento;
import br.udesc.ceavi.ppr.projeto.util.Moeda;

public class BancoDoValeComprovante implements ComprovantePagamento {

    @Override
    public String gerar(Pedido pedido, String autorizacao) {
        return "===== COMPROVANTE BANCO DO VALE =====\n"
                + "Pedido: " + pedido.getId() + "\n"
                + "Autorização: " + autorizacao + "\n"
                + "Valor pago: " + Moeda.formatar(pedido.getTotal()) + "\n"
                + "==============================";
    }
}
