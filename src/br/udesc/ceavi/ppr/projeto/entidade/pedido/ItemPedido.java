package br.udesc.ceavi.ppr.projeto.dominio.pedido;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;
import java.math.BigDecimal;

public class ItemPedido {
    private final ItemCardapio itemCardapio;
    private final int quantidade;

    public ItemPedido(ItemCardapio itemCardapio, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser positiva.");
        }
        this.itemCardapio = itemCardapio;
        this.quantidade = quantidade;
    }

    public BigDecimal subtotal() {
        return itemCardapio.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }
}