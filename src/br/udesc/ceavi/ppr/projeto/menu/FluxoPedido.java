package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Carrinho;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.ItemPedido;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.util.Moeda;

import java.util.List;

// Montagem do pedido: o cardápio é reexibido a cada item adicionado, com o carrinho e o subtotal atualizados.
// Usado pelo cliente (canal aplicativo) e pelo proprietário (balcão e telefone).
public class FluxoPedido {
    private final Console console;

    public FluxoPedido(Console console) {
        this.console = console;
    }

    // Devolve o pedido confirmado, ou null se o usuário voltar (o carrinho é descartado).
    public Pedido montar(Restaurante restaurante, Cliente cliente, CriadorPedido criador) {
        List<ItemCardapio> itens = restaurante.getItensCardapio();
        if (itens.isEmpty()) {
            console.escrever("Este restaurante ainda não tem itens no cardápio.");
            return null;
        }

        Carrinho carrinho = new Carrinho();
        while (true) {
            exibirCardapio(restaurante, itens, carrinho);
            String entrada = console.lerEntrada();

            if (entrada.equals("0")) {
                if (!carrinho.estaVazio()) {
                    console.escrever("Carrinho descartado.");
                }
                return null;
            }
            if (entrada.equalsIgnoreCase("F")) {
                Pedido pedido = finalizar(restaurante, cliente, criador, carrinho);
                if (pedido != null) {
                    return pedido;
                }
            } else {
                adicionarAoCarrinho(itens, carrinho, entrada);
            }
        }
    }

    private void exibirCardapio(Restaurante restaurante, List<ItemCardapio> itens, Carrinho carrinho) {
        int largura = Math.max(1, itens.stream().mapToInt(i -> i.getNome().length()).max().orElse(1));

        console.escrever("\n--- Cardápio: " + restaurante.getNome() + " ---");
        for (int i = 0; i < itens.size(); i++) {
            ItemCardapio item = itens.get(i);
            console.escrever(String.format("%d. %-" + largura + "s  %9s",
                    i + 1, item.getNome(), Moeda.formatar(item.getPreco())));
        }

        if (!carrinho.estaVazio()) {
            console.escrever("\nCarrinho:");
            for (ItemPedido item : carrinho.getItens()) {
                console.escrever(String.format("   %dx %s - %s",
                        item.getQuantidade(), item.getItem().getNome(), Moeda.formatar(item.subtotal())));
            }
            console.escrever("Subtotal: " + Moeda.formatar(carrinho.subtotal()));
        }

        console.escrever("\nF. Finalizar pedido");
        console.escrever("0. Voltar (descarta o carrinho)");
    }

    private void adicionarAoCarrinho(List<ItemCardapio> itens, Carrinho carrinho, String entrada) {
        int numero;
        try {
            numero = Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            numero = -1;
        }
        if (numero < 1 || numero > itens.size()) {
            console.escrever("Opção inválida.");
            return;
        }

        ItemCardapio item = itens.get(numero - 1);
        int quantidade = console.lerInteiro("Quantidade", 1, 99);
        carrinho.adicionar(item, quantidade);
        console.escrever("Adicionado: " + quantidade + "x " + item.getNome());
    }

    private Pedido finalizar(Restaurante restaurante, Cliente cliente, CriadorPedido criador, Carrinho carrinho) {
        if (carrinho.estaVazio()) {
            console.escrever("Adicione ao menos um item antes de finalizar.");
            return null;
        }
        console.escrever("\nSubtotal do pedido: " + Moeda.formatar(carrinho.subtotal()));
        if (!console.confirmar("Confirmar pedido")) {
            return null;
        }

        Pedido pedido = criador.criarPedido(restaurante, cliente, carrinho);
        restaurante.addPedido(pedido);
        console.escrever("\nPedido registrado!");
        console.escrever(pedido.mostrarResumo());
        return pedido;
    }
}
