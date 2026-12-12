package br.udesc.ceavi.ppr.projeto.entidade.pedido;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Itens escolhidos antes da confirmação; só vira Pedido quando o criador do canal é chamado.
public class Carrinho {
    private final List<ItemPedido> itens = new ArrayList<>();

    public void adicionar(ItemCardapio item, int quantidade) {
        for (ItemPedido existente : itens) {
            if (existente.getItem() == item) {
                existente.somarQuantidade(quantidade);
                return;
            }
        }
        itens.add(new ItemPedido(item, quantidade));
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public BigDecimal subtotal() {
        return ItemPedido.somarSubtotais(itens);
    }
}
