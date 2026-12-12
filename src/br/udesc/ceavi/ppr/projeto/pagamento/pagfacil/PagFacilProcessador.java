package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ProcessadorPagamento;

public class PagFacilProcessador implements ProcessadorPagamento {

    @Override
    public String processar(Pedido pedido) {
        return "PF-" + pedido.getId().replace("PED-", "");
    }
}
