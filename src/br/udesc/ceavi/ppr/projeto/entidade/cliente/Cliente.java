package br.udesc.ceavi.ppr.projeto.entidade.cliente;

import br.udesc.ceavi.ppr.projeto.entidade.usuario.Usuario;

public class Cliente extends Usuario {

    public Cliente(String nome, String email, String telefone) {
        super(nome, email, telefone);
    }
}
