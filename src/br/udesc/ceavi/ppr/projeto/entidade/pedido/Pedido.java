package br.udesc.ceavi.ppr.projeto.entidade.pedido;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {
    private final List<ItemCardapio> itens = new ArrayList<>();

    public void adicionarItem(ItemCardapio item) {
        itens.add(item);
    }

    public List<ItemCardapio> getItens() {
        return Collections.unmodifiableList(itens);
    }
}