package br.udesc.ceavi.ppr.projeto.entidade.cardapio;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Cardapio {
    private static final int LARGURA = 50;
    private static final NumberFormat MOEDA =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private final List<ItemCardapio> itens = new ArrayList<>();

    public void adicionarItem(ItemCardapio item) {
        itens.add(item);
    }

    public List<ItemCardapio> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public String mostrarCardapio() {
        StringBuilder sb = new StringBuilder();
        String linhaDupla = "=".repeat(LARGURA);
        String linhaSimples = "-".repeat(LARGURA);

        sb.append(linhaDupla).append("\n");
        sb.append(centralizar("CARDÁPIO RANGOJA")).append("\n");
        sb.append(linhaDupla).append("\n");

        if (itens.isEmpty()) {
            sb.append(centralizar("Nenhum item cadastrado.")).append("\n");
            return sb.append(linhaDupla).append("\n").toString();
        }

        Map<String, List<ItemCardapio>> porCategoria = itens.stream()
                .collect(Collectors.groupingBy(
                        item -> item.getCategoria().toString(),
                        LinkedHashMap::new,
                        Collectors.toList()));

        porCategoria.forEach((categoria, lista) -> {
            sb.append("\n» ").append(categoria.toUpperCase()).append("\n");
            sb.append(linhaSimples).append("\n");

            for (ItemCardapio item : lista) {
                String preco = MOEDA.format(item.getPreco());
                int pontos = Math.max(1, LARGURA - item.getNome().length() - preco.length());

                sb.append(item.getNome())
                  .append(".".repeat(pontos))
                  .append(preco).append("\n");
                sb.append("   ").append(item.getDescricao()).append("\n");
                sb.append("   Preparo: ").append(item.getTempoPreparo()).append(" min\n");
            }
        });

        sb.append("\n").append(linhaDupla).append("\n");
        return sb.toString();
    }

    private static String centralizar(String texto) {
        int esquerda = Math.max(0, (LARGURA - texto.length()) / 2);
        return " ".repeat(esquerda) + texto;
    }
}