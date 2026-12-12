package br.udesc.ceavi.ppr.projeto.app;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Categoria;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.cozinheiro.Cozinheiro;
import br.udesc.ceavi.ppr.projeto.entidade.entregador.Entregador;
import br.udesc.ceavi.ppr.projeto.entidade.proprietario.Proprietario;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.StatusRestaurante;
import br.udesc.ceavi.ppr.projeto.repository.RepositoryMockInterface;
import br.udesc.ceavi.ppr.projeto.repository.RestauranteRepository;

import java.math.BigDecimal;

// Dados de exemplo para a demonstração não começar com o sistema vazio.
final class DadosIniciais {
    private DadosIniciais() {
    }

    static void carregar(RepositoryMockInterface<Cliente> clientes,
                         RepositoryMockInterface<Proprietario> proprietarios,
                         RestauranteRepository restaurantes) {
        clientes.save(new Cliente("Ana Souza", "ana@email.com", "(47) 99999-1111"));
        clientes.save(new Cliente("Bruno Lima", "bruno@email.com", "(47) 99999-2222"));

        Proprietario ze = new Proprietario("Zé Silva", "ze@rangoja.com", "(47) 99999-0001");
        Proprietario maria = new Proprietario("Maria Costa", "maria@rangoja.com", "(47) 99999-0002");
        proprietarios.save(ze);
        proprietarios.save(maria);

        Restaurante lanchonete = new Restaurante(ze, "Rua XV de Novembro, 100 - Ibirama",
                "Lanchonete do Zé", StatusRestaurante.ABERTO);
        lanchonete.getCardapioPrincipal().adicionarItem(new ItemCardapio(
                "X-Salada", "Pão, carne, queijo e salada", new BigDecimal("22.00"), Categoria.PRINCIPAL, 15));
        lanchonete.getCardapioPrincipal().adicionarItem(new ItemCardapio(
                "Refrigerante", "Lata de 350 ml", new BigDecimal("6.00"), Categoria.BEBIDA, 2));
        lanchonete.getCardapioPrincipal().adicionarItem(new ItemCardapio(
                "Batata frita", "Porção de 300 g", new BigDecimal("18.00"), Categoria.ENTRADA, 10));
        lanchonete.addFuncionario(new Cozinheiro("Carlos Mendes", "carlos@rangoja.com", "(47) 98888-0001", lanchonete));
        lanchonete.addFuncionario(new Entregador("João Pereira", "joao@rangoja.com", "(47) 98888-0002", lanchonete));
        restaurantes.save(lanchonete);

        Restaurante confeitaria = new Restaurante(maria, "Av. Getúlio Vargas, 250 - Ibirama",
                "Doce Vale", StatusRestaurante.ABERTO);
        confeitaria.getCardapioPrincipal().adicionarItem(new ItemCardapio(
                "Brownie", "Brownie de chocolate", new BigDecimal("12.00"), Categoria.SOBREMESA, 5));
        confeitaria.getCardapioPrincipal().adicionarItem(new ItemCardapio(
                "Torta de limão", "Fatia com merengue", new BigDecimal("15.00"), Categoria.SOBREMESA, 5));
        confeitaria.addFuncionario(new Cozinheiro("Paula Rocha", "paula@rangoja.com", "(47) 98888-0003", confeitaria));
        confeitaria.addFuncionario(new Entregador("Marcos Dias", "marcos@rangoja.com", "(47) 98888-0004", confeitaria));
        restaurantes.save(confeitaria);
    }
}
