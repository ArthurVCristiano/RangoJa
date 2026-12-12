package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.ServicoAntifraude;

import java.math.BigDecimal;

public class PagFacilAntifraude implements ServicoAntifraude {
    private static final BigDecimal LIMITE = new BigDecimal("500.00");

    @Override
    public boolean aprovar(Pedido pedido) {
        return pedido.getTotal().compareTo(LIMITE) <= 0;
    }
}
