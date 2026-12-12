package br.udesc.ceavi.ppr.projeto.canal.telefone;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.config.Configuracao;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.CanalVenda;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Carrinho;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;

import java.math.BigDecimal;

public class CriadorPedidoTelefone extends CriadorPedido {
    private static final BigDecimal TAXA_ATENDIMENTO = new BigDecimal("3.00");

    public CriadorPedidoTelefone(Configuracao configuracao) {
        super(configuracao);
    }

    // Telefone cobra uma taxa fixa de atendimento e tem entrega.
    @Override
    public Pedido criarPedido(Restaurante restaurante, Cliente cliente, Carrinho carrinho) {
        Pedido pedido = new Pedido(proximoId(), restaurante, cliente, CanalVenda.TELEFONE,
                true, percentualTaxaServico(), TAXA_ATENDIMENTO, carrinho);
        atribuirEntregadorDisponivel(pedido);
        return pedido;
    }
}
