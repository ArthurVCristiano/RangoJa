package br.udesc.ceavi.ppr.projeto.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Cada opção do menu principal aponta para o menu de um perfil (o Map liga o rótulo ao menu, sem if/else por perfil).
public class MenuPrincipal extends Menu {
    private final Map<String, Menu> perfis;

    public MenuPrincipal(Console console, Map<String, Menu> perfis) {
        super(console);
        this.perfis = perfis;
    }

    @Override
    public void exibir() {
        List<String> rotulos = new ArrayList<>(perfis.keySet());
        int opcao;
        do {
            console.escrever("\n===== RangoJá =====");
            for (int i = 0; i < rotulos.size(); i++) {
                console.escrever((i + 1) + ". " + rotulos.get(i));
            }
            console.escrever("0. Sair");

            opcao = console.lerOpcao();
            if (opcao >= 1 && opcao <= rotulos.size()) {
                perfis.get(rotulos.get(opcao - 1)).exibir();
            } else if (opcao == 0) {
                console.escrever("Até logo!");
            } else {
                console.escrever("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
