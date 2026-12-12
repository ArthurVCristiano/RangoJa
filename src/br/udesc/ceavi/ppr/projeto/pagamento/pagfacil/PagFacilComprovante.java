package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ComprovantePagamento;
import br.udesc.ceavi.ppr.projeto.util.Moeda;

public class PagFacilComprovante implements ComprovantePagamento {

    @Override
    public String gerar(Pedido pedido, String autorizacao) {
        return "===== COMPROVANTE PAGFÁCIL =====\n"
                + "Pedido: " + pedido.getId() + "\n"
                + "Autorização: " + autorizacao + "\n"
                + "Valor pago: " + Moeda.formatar(pedido.getTotal()) + "\n"
                + "==============================";
    }
}
