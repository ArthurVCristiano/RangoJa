package br.udesc.ceavi.ppr.projeto.app;

import br.udesc.ceavi.ppr.projeto.canal.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.canal.aplicativo.CriadorPedidoAplicativo;
import br.udesc.ceavi.ppr.projeto.canal.balcao.CriadorPedidoBalcao;
import br.udesc.ceavi.ppr.projeto.canal.telefone.CriadorPedidoTelefone;
import br.udesc.ceavi.ppr.projeto.config.Configuracao;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.proprietario.Proprietario;
import br.udesc.ceavi.ppr.projeto.menu.Console;
import br.udesc.ceavi.ppr.projeto.menu.FluxoPagamento;
import br.udesc.ceavi.ppr.projeto.menu.FluxoPedido;
import br.udesc.ceavi.ppr.projeto.menu.Menu;
import br.udesc.ceavi.ppr.projeto.menu.MenuAdministracao;
import br.udesc.ceavi.ppr.projeto.menu.MenuCliente;
import br.udesc.ceavi.ppr.projeto.menu.MenuPrincipal;
import br.udesc.ceavi.ppr.projeto.menu.MenuProprietario;
import br.udesc.ceavi.ppr.projeto.pagamento.ServicoPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.abstrato.FabricaPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.bancodovale.BancoDoValeFactory;
import br.udesc.ceavi.ppr.projeto.pagamento.pagfacil.PagFacilFactory;
import br.udesc.ceavi.ppr.projeto.repository.RepositorioMemoria;
import br.udesc.ceavi.ppr.projeto.repository.RepositoryMockInterface;
import br.udesc.ceavi.ppr.projeto.repository.RestauranteRepository;

import java.util.LinkedHashMap;
import java.util.Map;

// Ponto único de composição: é aqui que as dependências são criadas e entregues a quem precisa.
// O Singleton (Configuracao) só é acessado aqui e injetado nas demais classes.
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Configuracao configuracao = Configuracao.getInstancia();
        Console console = new Console(System.in);

        RepositoryMockInterface<Cliente> clientes = new RepositorioMemoria<>();
        RepositoryMockInterface<Proprietario> proprietarios = new RepositorioMemoria<>();
        RestauranteRepository restaurantes = new RestauranteRepository();
        DadosIniciais.carregar(clientes, proprietarios, restaurantes);

        // Abstract Factory (RF05): um provedor de pagamento por fábrica
        Map<String, FabricaPagamento> provedores = new LinkedHashMap<>();
        provedores.put("PagFácil", new PagFacilFactory());
        provedores.put("Banco do Vale", new BancoDoValeFactory());
        FluxoPagamento fluxoPagamento = new FluxoPagamento(console, new ServicoPagamento(provedores));

        // Factory Method (RF04): o cliente usa o aplicativo; o proprietário registra balcão e telefone
        Map<String, CriadorPedido> canaisDoProprietario = new LinkedHashMap<>();
        canaisDoProprietario.put("Balcão", new CriadorPedidoBalcao(configuracao));
        canaisDoProprietario.put("Telefone", new CriadorPedidoTelefone(configuracao));
        FluxoPedido fluxoPedido = new FluxoPedido(console);

        // Um menu por perfil de usuário
        Map<String, Menu> perfis = new LinkedHashMap<>();
        perfis.put("Entrar como Cliente", new MenuCliente(console, clientes, restaurantes,
                new CriadorPedidoAplicativo(configuracao), fluxoPedido, fluxoPagamento));
        perfis.put("Entrar como Proprietário", new MenuProprietario(console, proprietarios, restaurantes, clientes,
                canaisDoProprietario, fluxoPedido, fluxoPagamento));
        perfis.put("Administração", new MenuAdministracao(console, configuracao));

        new MenuPrincipal(console, perfis).exibir();
    }
}
