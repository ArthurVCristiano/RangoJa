package br.udesc.ceavi.ppr.projeto.canal.aplicativo;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.dominio.pedido.Pedido;

public class CriadorPedidoAplicativo extends CriadorPedido {
    @Override
    public Pedido criarPedido() {
        return new Pedido();
    }
}