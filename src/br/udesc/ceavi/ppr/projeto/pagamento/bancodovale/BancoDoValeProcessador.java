package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ProcessadorPagamento;

public class BancoDoValeProcessador implements ProcessadorPagamento {

    @Override
    public String processar(Pedido pedido) {
        return "BV-" + pedido.getId().replace("PED-", "");
    }
}
