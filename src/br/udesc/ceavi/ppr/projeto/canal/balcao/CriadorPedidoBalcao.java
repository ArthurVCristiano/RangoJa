package br.udesc.ceavi.ppr.projeto.canal.balcao;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.config.Configuracao;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.CanalVenda;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Carrinho;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;

import java.math.BigDecimal;

public class CriadorPedidoBalcao extends CriadorPedido {

    public CriadorPedidoBalcao(Configuracao configuracao) {
        super(configuracao);
    }

    // Balcão não tem entrega: o pedido nasce sem entregador e não aceita receber um.
    @Override
    public Pedido criarPedido(Restaurante restaurante, Cliente cliente, Carrinho carrinho) {
        return new Pedido(proximoId(), restaurante, cliente, CanalVenda.BALCAO,
                false, percentualTaxaServico(), BigDecimal.ZERO, carrinho);
    }
}
