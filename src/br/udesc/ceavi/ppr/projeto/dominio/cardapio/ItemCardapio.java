package br.udesc.ceavi.ppr.projeto.dominio.cardapio;

import java.math.BigDecimal;

public class ItemCardapio {
    private final String nome;
    private final BigDecimal preco;
    private final Categoria categoria;

    public ItemCardapio(String nome, BigDecimal preco, Categoria categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public Categoria getCategoria() {
        return categoria;
    }
}