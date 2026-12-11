package br.udesc.ceavi.ppr.projeto.entidade.proprietario;

import java.util.ArrayList;

import br.udesc.ceavi.ppr.projeto.entidade.funcionario.Funcionario;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.entidade.usuario.Usuario;

public class Proprietario extends Usuario {

	public Proprietario(String nome, String email, String telefone) {
		super(nome, email, telefone);
		// TODO Auto-generated constructor stub
	}

	public void cadastrarFuncionarios(Restaurante restaurante, ArrayList<Funcionario> funcionarios) {
		
	}
}
