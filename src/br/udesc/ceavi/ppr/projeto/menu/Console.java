package br.udesc.ceavi.ppr.projeto.menu;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

// Toda a leitura e escrita do console fica aqui; os menus não usam Scanner nem System.out direto.
public class Console {
    private final Scanner scanner;

    public Console(InputStream entrada) {
        this.scanner = new Scanner(entrada);
    }

    public void escrever(String texto) {
        System.out.println(texto);
    }

    public String lerEntrada() {
        System.out.print("Opção: ");
        return scanner.nextLine().trim();
    }

    // Devolve -1 quando o usuário digita algo que não é número.
    public int lerOpcao() {
        try {
            return Integer.parseInt(lerEntrada());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String lerTextoOpcional(String rotulo) {
        System.out.print(rotulo + ": ");
        return scanner.nextLine().trim();
    }

    public String lerTexto(String rotulo) {
        while (true) {
            String texto = lerTextoOpcional(rotulo);
            if (!texto.isEmpty()) {
                return texto;
            }
            escrever("Este campo é obrigatório.");
        }
    }

    public int lerInteiro(String rotulo, int minimo, int maximo) {
        while (true) {
            try {
                int valor = Integer.parseInt(lerTextoOpcional(rotulo));
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            escrever("Informe um número inteiro entre " + minimo + " e " + maximo + ".");
        }
    }

    public BigDecimal lerDecimal(String rotulo, BigDecimal minimo, BigDecimal maximo) {
        while (true) {
            try {
                BigDecimal valor = new BigDecimal(lerTextoOpcional(rotulo).replace(',', '.'));
                if (valor.compareTo(minimo) >= 0 && valor.compareTo(maximo) <= 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            escrever("Informe um valor entre " + minimo.toPlainString() + " e " + maximo.toPlainString() + ".");
        }
    }

    public boolean confirmar(String pergunta) {
        while (true) {
            String resposta = lerTextoOpcional(pergunta + " (s/n)");
            if (resposta.equalsIgnoreCase("s")) {
                return true;
            }
            if (resposta.equalsIgnoreCase("n")) {
                return false;
            }
            escrever("Responda com s ou n.");
        }
    }

    // Lista numerada com "0. Voltar". Devolve o item escolhido ou null se voltar/inválido.
    public <T> T escolher(String titulo, List<T> opcoes, Function<T, String> descricao) {
        escrever("\n--- " + titulo + " ---");
        for (int i = 0; i < opcoes.size(); i++) {
            escrever((i + 1) + ". " + descricao.apply(opcoes.get(i)));
        }
        escrever("0. Voltar");
        int opcao = lerOpcao();
        if (opcao >= 1 && opcao <= opcoes.size()) {
            return opcoes.get(opcao - 1);
        }
        if (opcao != 0) {
            escrever("Opção inválida.");
        }
        return null;
    }
}
