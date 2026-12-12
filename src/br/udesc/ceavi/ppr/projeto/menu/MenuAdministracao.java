package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.config.Configuracao;

import java.math.BigDecimal;

// Configurações globais da plataforma (RF03). A configuração chega por injeção, sem dependência escondida.
public class MenuAdministracao extends Menu {
    private final Configuracao configuracao;

    public MenuAdministracao(Console console, Configuracao configuracao) {
        super(console);
        this.configuracao = configuracao;
    }

    @Override
    public void exibir() {
        int opcao;
        do {
            console.escrever("\n--- Administração ---");
            console.escrever("1. Ver configurações");
            console.escrever("2. Alterar taxa de serviço");
            console.escrever("3. Alterar raio de entrega");
            console.escrever("0. Voltar");

            opcao = console.lerOpcao();
            switch (opcao) {
                case 1 -> verConfiguracoes();
                case 2 -> alterarTaxaServico();
                case 3 -> alterarRaioEntrega();
                case 0 -> { }
                default -> console.escrever("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void verConfiguracoes() {
        console.escrever("Taxa de serviço: " + configuracao.getTaxaServicoPercentual().toPlainString() + "%");
        console.escrever("Raio máximo de entrega: " + configuracao.getRaioMaximoEntregaKm().toPlainString() + " km");
    }

    private void alterarTaxaServico() {
        configuracao.setTaxaServicoPercentual(
                console.lerDecimal("Nova taxa de serviço (%)", BigDecimal.ZERO, new BigDecimal("100")));
        console.escrever("Taxa de serviço atualizada.");
    }

    private void alterarRaioEntrega() {
        configuracao.setRaioMaximoEntregaKm(
                console.lerDecimal("Novo raio máximo (km)", new BigDecimal("0.1"), new BigDecimal("500")));
        console.escrever("Raio de entrega atualizado.");
    }
}
