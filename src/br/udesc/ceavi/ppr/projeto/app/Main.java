package br.udesc.ceavi.ppr.projeto.app;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Cardapio;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Categoria;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;

import java.math.BigDecimal;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
    Cardapio cardapio = new Cardapio();

    cardapio.adicionarItem(new ItemCardapio(
        "Hambúrguer artesanal", "Pão, carne, queijo e salada", new BigDecimal("28.90"), Categoria.PRINCIPAL, 20));
    cardapio.adicionarItem(new ItemCardapio(
        "Refrigerante", "Lata de 350 ml", new BigDecimal("6.50"), Categoria.BEBIDA, 2));
    cardapio.adicionarItem(new ItemCardapio(
        "Brownie", "Brownie de chocolate", new BigDecimal("12.00"), Categoria.SOBREMESA, 5));

    System.out.println(cardapio.mostrarCardapio());

    Pedido pedido = new Pedido();
    pedido.adicionarItem((new ItemCardapio( "Hambúrguer artesanal", "Pão, carne, queijo e salada", new BigDecimal("28.90"), Categoria.PRINCIPAL, 20)));
    }
}