package br.udesc.ceavi.ppr.projeto.canal.balcao;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.dominio.pedido.Pedido;

public class CriadorPedidoBalcao extends CriadorPedido {
    @Override
    public Pedido criarPedido() {
        return new Pedido();
    }
}