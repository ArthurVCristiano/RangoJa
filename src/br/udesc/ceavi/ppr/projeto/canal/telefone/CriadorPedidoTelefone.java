package br.udesc.ceavi.ppr.projeto.canal.telefone;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;

public class CriadorPedidoTelefone extends CriadorPedido {
    @Override
    public Pedido criarPedido() {
        return new Pedido();
    }
}