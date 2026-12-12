package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.ServicoPagamento;
import br.udesc.ceavi.ppr.projeto.util.Moeda;

import java.util.List;
import java.util.Optional;

// Pagamento de pedidos pendentes. Usado pelo cliente ("Pagar pedido") e pelo proprietário ("Receber pagamento").
public class FluxoPagamento {
    private final Console console;
    private final ServicoPagamento servicoPagamento;

    public FluxoPagamento(Console console, ServicoPagamento servicoPagamento) {
        this.console = console;
        this.servicoPagamento = servicoPagamento;
    }

    public void executar(List<Pedido> pedidos) {
        List<Pedido> pendentes = pedidos.stream().filter(p -> !p.isPago()).toList();
        if (pendentes.isEmpty()) {
            console.escrever("Nenhum pedido pendente de pagamento.");
            return;
        }

        Pedido pedido = console.escolher("Pedidos pendentes", pendentes,
                p -> p.getId() + " - " + p.getRestaurante().getNome() + " - " + Moeda.formatar(p.getTotal()));
        if (pedido == null) {
            return;
        }
        String provedor = console.escolher("Provedor de pagamento", servicoPagamento.getNomesProvedores(), nome -> nome);
        if (provedor == null) {
            return;
        }

        Optional<String> comprovante = servicoPagamento.pagar(pedido, provedor);
        console.escrever(comprovante.orElse("Pagamento recusado pelo antifraude de " + provedor + "."));
    }
}
