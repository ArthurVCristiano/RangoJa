package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Categoria;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.proprietario.Proprietario;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.StatusRestaurante;
import br.udesc.ceavi.ppr.projeto.repository.RepositoryMockInterface;
import br.udesc.ceavi.ppr.projeto.repository.RestauranteRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

// Perfil Proprietário: gerencia os PRÓPRIOS restaurantes e cardápios e registra pedidos de balcão e telefone.
public class MenuProprietario extends Menu {
    private final RepositoryMockInterface<Proprietario> proprietarios;
    private final RestauranteRepository restaurantes;
    private final RepositoryMockInterface<Cliente> clientes;
    private final Map<String, CriadorPedido> canais;
    private final FluxoPedido fluxoPedido;
    private final FluxoPagamento fluxoPagamento;

    public MenuProprietario(Console console, RepositoryMockInterface<Proprietario> proprietarios,
                            RestauranteRepository restaurantes, RepositoryMockInterface<Cliente> clientes,
                            Map<String, CriadorPedido> canais, FluxoPedido fluxoPedido,
                            FluxoPagamento fluxoPagamento) {
        super(console);
        this.proprietarios = proprietarios;
        this.restaurantes = restaurantes;
        this.clientes = clientes;
        this.canais = canais;
        this.fluxoPedido = fluxoPedido;
        this.fluxoPagamento = fluxoPagamento;
    }

    @Override
    public void exibir() {
        Proprietario proprietario = selecionarUsuario("Entrar como Proprietário", proprietarios, Proprietario::new);
        if (proprietario == null) {
            return;
        }

        int opcao;
        do {
            console.escrever("\n--- Proprietário: " + proprietario.getNome() + " ---");
            console.escrever("1. Cadastrar restaurante");
            console.escrever("2. Cadastrar item no cardápio");
            console.escrever("3. Registrar pedido (balcão ou telefone)");
            console.escrever("4. Receber pagamento");
            console.escrever("5. Pedidos do restaurante");
            console.escrever("0. Voltar");

            opcao = console.lerOpcao();
            switch (opcao) {
                case 1 -> cadastrarRestaurante(proprietario);
                case 2 -> cadastrarItem(proprietario);
                case 3 -> registrarPedido(proprietario);
                case 4 -> fluxoPagamento.executar(restaurantes.buscarPedidosPorProprietario(proprietario));
                case 5 -> listarPedidos(proprietario);
                case 0 -> { }
                default -> console.escrever("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarRestaurante(Proprietario proprietario) {
        String nome = console.lerTexto("Nome do restaurante");
        String endereco = console.lerTexto("Endereço");
        Restaurante restaurante = new Restaurante(proprietario, endereco, nome, StatusRestaurante.ABERTO);
        restaurantes.save(restaurante);
        console.escrever("Restaurante cadastrado: " + restaurante.getNome());
    }

    private void cadastrarItem(Proprietario proprietario) {
        Restaurante restaurante = escolherRestaurante(proprietario);
        if (restaurante == null) {
            return;
        }

        String nome = console.lerTexto("Nome do item");
        String descricao = console.lerTexto("Descrição");
        BigDecimal preco = console.lerDecimal("Preço", new BigDecimal("0.01"), new BigDecimal("100000"))
                .setScale(2, RoundingMode.HALF_UP);
        Categoria categoria = console.escolher("Categoria", List.of(Categoria.values()), Categoria::toString);
        if (categoria == null) {
            return;
        }
        int tempoPreparo = console.lerInteiro("Tempo de preparo (min)", 1, 480);

        restaurante.getCardapioPrincipal().adicionarItem(new ItemCardapio(nome, descricao, preco, categoria, tempoPreparo));
        console.escrever("Item cadastrado em " + restaurante.getNome() + ": " + nome);
    }

    private void registrarPedido(Proprietario proprietario) {
        Restaurante restaurante = escolherRestaurante(proprietario);
        if (restaurante == null) {
            return;
        }
        String canal = console.escolher("Canal de venda", List.copyOf(canais.keySet()), Function.identity());
        if (canal == null) {
            return;
        }
        Cliente cliente = selecionarUsuario("Cliente do pedido", clientes, Cliente::new);
        if (cliente == null) {
            return;
        }
        fluxoPedido.montar(restaurante, cliente, canais.get(canal));
    }

    private void listarPedidos(Proprietario proprietario) {
        List<Restaurante> proprios = restaurantes.buscarPorProprietario(proprietario);
        if (proprios.isEmpty()) {
            console.escrever("Você ainda não tem restaurantes cadastrados.");
            return;
        }
        for (Restaurante restaurante : proprios) {
            console.escrever("\n=== " + restaurante.getNome() + " ===");
            if (restaurante.getPedidos().isEmpty()) {
                console.escrever("Nenhum pedido.");
            }
            restaurante.getPedidos().forEach(p -> console.escrever(p.mostrarResumo() + "\n"));
        }
    }

    // O proprietário só enxerga e altera os próprios restaurantes.
    private Restaurante escolherRestaurante(Proprietario proprietario) {
        List<Restaurante> proprios = restaurantes.buscarPorProprietario(proprietario);
        if (proprios.isEmpty()) {
            console.escrever("Cadastre um restaurante primeiro.");
            return null;
        }
        return console.escolher("Seus restaurantes", proprios, Restaurante::resumo);
    }
}
