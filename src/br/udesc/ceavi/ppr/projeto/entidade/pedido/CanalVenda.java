package br.udesc.ceavi.ppr.projeto.entidade.pedido;

public enum CanalVenda {
    APLICATIVO("Aplicativo"),
    BALCAO("Balcão"),
    TELEFONE("Telefone");

    private final String descricao;

    CanalVenda(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
