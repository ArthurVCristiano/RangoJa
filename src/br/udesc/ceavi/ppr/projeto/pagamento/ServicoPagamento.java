package br.udesc.ceavi.ppr.projeto.pagamento;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.FabricaPagamento;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Cliente da Abstract Factory: usa a fábrica do provedor escolhido sem conhecer as classes concretas.
public class ServicoPagamento {
    private final Map<String, FabricaPagamento> provedores;

    public ServicoPagamento(Map<String, FabricaPagamento> provedores) {
        this.provedores = new LinkedHashMap<>(provedores);
    }

    public List<String> getNomesProvedores() {
        return List.copyOf(provedores.keySet());
    }

    // Devolve o comprovante, ou vazio se o antifraude do provedor recusar.
    public Optional<String> pagar(Pedido pedido, String nomeProvedor) {
        if (pedido.isPago()) {
            throw new IllegalStateException("O pedido " + pedido.getId() + " já foi pago.");
        }
        FabricaPagamento fabrica = provedores.get(nomeProvedor);
        if (!fabrica.criarAntifraude().aprovar(pedido)) {
            return Optional.empty();
        }
        String autorizacao = fabrica.criarProcessador().processar(pedido);
        pedido.marcarComoPago();
        return Optional.of(fabrica.criarComprovante().gerar(pedido, autorizacao));
    }
}
