package br.udesc.ceavi.ppr.projeto.canal;

import br.udesc.ceavi.ppr.projeto.config.Configuracao;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Carrinho;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;

import java.math.BigDecimal;

// Factory Method (RF04): cada canal de venda decide como o Pedido é criado.
// A configuração é injetada pelo construtor, sem chamar o Singleton de dentro da classe.
public abstract class CriadorPedido {
    private final Configuracao configuracao;

    protected CriadorPedido(Configuracao configuracao) {
        this.configuracao = configuracao;
    }

    public abstract Pedido criarPedido(Restaurante restaurante, Cliente cliente, Carrinho carrinho);

    protected String proximoId() {
        return configuracao.getGeradorIds().proximoIdPedido();
    }

    protected BigDecimal percentualTaxaServico() {
        return configuracao.getTaxaServicoPercentual();
    }

    protected void atribuirEntregadorDisponivel(Pedido pedido) {
        pedido.getRestaurante().buscarEntregadorDisponivel().ifPresent(pedido::atribuirEntregador);
    }
}
