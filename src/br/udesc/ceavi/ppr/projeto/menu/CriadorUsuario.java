package br.udesc.ceavi.ppr.projeto.menu;

import br.udesc.ceavi.ppr.projeto.entidade.usuario.Usuario;

// Permite passar o construtor do perfil (Cliente::new, Proprietario::new) para o cadastro genérico.
@FunctionalInterface
public interface CriadorUsuario<T extends Usuario> {
    T criar(String nome, String email, String telefone);
}
