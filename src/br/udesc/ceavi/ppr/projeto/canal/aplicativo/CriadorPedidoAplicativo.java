package br.udesc.ceavi.ppr.projeto.canal.aplicativo;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.config.Configuracao;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.CanalVenda;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Carrinho;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;

import java.math.BigDecimal;

public class CriadorPedidoAplicativo extends CriadorPedido {

    public CriadorPedidoAplicativo(Configuracao configuracao) {
        super(configuracao);
    }

    @Override
    public Pedido criarPedido(Restaurante restaurante, Cliente cliente, Carrinho carrinho) {
        Pedido pedido = new Pedido(proximoId(), restaurante, cliente, CanalVenda.APLICATIVO,
                true, percentualTaxaServico(), BigDecimal.ZERO, carrinho);
        atribuirEntregadorDisponivel(pedido);
        return pedido;
    }
}
