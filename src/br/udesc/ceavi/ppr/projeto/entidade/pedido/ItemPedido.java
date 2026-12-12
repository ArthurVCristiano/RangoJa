package br.udesc.ceavi.ppr.projeto.entidade.pedido;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;

import java.math.BigDecimal;
import java.util.Collection;

public class ItemPedido {
    private final ItemCardapio item;
    // preço copiado no momento da compra: mudanças no cardápio não alteram pedidos antigos
    private final BigDecimal precoUnitario;
    private int quantidade;

    public ItemPedido(ItemCardapio item, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.item = item;
        this.precoUnitario = item.getPreco();
        this.quantidade = quantidade;
    }

    public void somarQuantidade(int adicional) {
        if (adicional <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade += adicional;
    }

    public BigDecimal subtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public static BigDecimal somarSubtotais(Collection<ItemPedido> itens) {
        return itens.stream().map(ItemPedido::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public ItemCardapio getItem() {
        return item;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
