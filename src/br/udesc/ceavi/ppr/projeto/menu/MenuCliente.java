package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Cardapio;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.repository.RepositoryMockInterface;
import br.udesc.ceavi.ppr.projeto.repository.RestauranteRepository;

import java.util.List;

// Perfil Cliente: ver restaurantes, montar o carrinho (canal aplicativo), pagar e acompanhar os próprios pedidos.
public class MenuCliente extends Menu {
    private final RepositoryMockInterface<Cliente> clientes;
    private final RestauranteRepository restaurantes;
    private final CriadorPedido criadorPedido;
    private final FluxoPedido fluxoPedido;
    private final FluxoPagamento fluxoPagamento;

    public MenuCliente(Console console, RepositoryMockInterface<Cliente> clientes, RestauranteRepository restaurantes,
                       CriadorPedido criadorPedido, FluxoPedido fluxoPedido, FluxoPagamento fluxoPagamento) {
        super(console);
        this.clientes = clientes;
        this.restaurantes = restaurantes;
        this.criadorPedido = criadorPedido;
        this.fluxoPedido = fluxoPedido;
        this.fluxoPagamento = fluxoPagamento;
    }

    @Override
    public void exibir() {
        Cliente cliente = selecionarUsuario("Entrar como Cliente", clientes, Cliente::new);
        if (cliente == null) {
            return;
        }

        int opcao;
        do {
            console.escrever("\n--- Cliente: " + cliente.getNome() + " ---");
            console.escrever("1. Ver restaurantes e cardápios");
            console.escrever("2. Fazer pedido (canal aplicativo)");
            console.escrever("3. Pagar pedido");
            console.escrever("4. Meus pedidos");
            console.escrever("0. Voltar");

            opcao = console.lerOpcao();
            switch (opcao) {
                case 1 -> verRestaurantes();
                case 2 -> fazerPedido(cliente);
                case 3 -> fluxoPagamento.executar(restaurantes.buscarPedidosPorCliente(cliente));
                case 4 -> listarPedidos(cliente);
                case 0 -> { }
                default -> console.escrever("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void verRestaurantes() {
        Restaurante restaurante = console.escolher("Restaurantes", restaurantes.get(), Restaurante::resumo);
        if (restaurante == null) {
            return;
        }
        if (restaurante.getCardapios().isEmpty()) {
            console.escrever("Este restaurante ainda não tem cardápio.");
            return;
        }
        for (Cardapio cardapio : restaurante.getCardapios()) {
            console.escrever(cardapio.mostrarCardapio());
        }
    }

    private void fazerPedido(Cliente cliente) {
        Restaurante restaurante = console.escolher("Restaurantes", restaurantes.get(), Restaurante::resumo);
        if (restaurante != null) {
            fluxoPedido.montar(restaurante, cliente, criadorPedido);
        }
    }

    private void listarPedidos(Cliente cliente) {
        List<Pedido> pedidos = restaurantes.buscarPedidosPorCliente(cliente);
        if (pedidos.isEmpty()) {
            console.escrever("Você ainda não fez pedidos.");
            return;
        }
        console.escrever("\n--- Meus pedidos ---");
        pedidos.forEach(p -> console.escrever(p.mostrarResumo() + "\n"));
    }
}
