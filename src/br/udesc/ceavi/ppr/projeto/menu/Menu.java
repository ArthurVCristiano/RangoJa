package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.entidade.usuario.Usuario;
import br.udesc.ceavi.ppr.projeto.repository.RepositoryMockInterface;

import java.util.List;

// Base de todos os menus. Cada perfil de usuário tem o seu menu, com as funcionalidades que o perfil pode usar.
public abstract class Menu {
    protected final Console console;

    protected Menu(Console console) {
        this.console = console;
    }

    public abstract void exibir();

    // Sem login na E1: o usuário escolhe um perfil já cadastrado ou cadastra um novo.
    protected <T extends Usuario> T selecionarUsuario(String titulo, RepositoryMockInterface<T> repositorio,
                                                      CriadorUsuario<T> criador) {
        List<T> usuarios = repositorio.get();
        int cadastrar = usuarios.size() + 1;

        console.escrever("\n--- " + titulo + " ---");
        for (int i = 0; i < usuarios.size(); i++) {
            console.escrever((i + 1) + ". " + usuarios.get(i).getNome());
        }
        console.escrever(cadastrar + ". Cadastrar novo");
        console.escrever("0. Voltar");

        int opcao = console.lerOpcao();
        if (opcao == cadastrar) {
            T novo = criador.criar(
                    console.lerTexto("Nome"),
                    console.lerTextoOpcional("E-mail"),
                    console.lerTextoOpcional("Telefone"));
            repositorio.save(novo);
            console.escrever("Cadastrado: " + novo.getNome());
            return novo;
        }
        if (opcao >= 1 && opcao <= usuarios.size()) {
            return usuarios.get(opcao - 1);
        }
        if (opcao != 0) {
            console.escrever("Opção inválida.");
        }
        return null;
    }
}
