package br.udesc.ceavi.ppr.projeto.entidade.cardapio;

import java.math.BigDecimal;

// RF01: cadastrar restaurantes e itens de cardápio com nome, descrição, preço, categoria e tempo de preparo.

public class ItemCardapio {
    private final String nome;
    private final String descricao;
    private final BigDecimal preco;
    private final Categoria categoria;
    private final int tempo_preparo;

    public ItemCardapio(String nome, String descricao , BigDecimal preco, Categoria categoria, int tempo) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.descricao = descricao;
        this.tempo_preparo = tempo;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }


    public BigDecimal getPreco() {
        return preco;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public int getTempoPreparo() {
        return tempo_preparo;
    }

}