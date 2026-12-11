package br.udesc.ceavi.ppr.projeto.entidade.cozinheiro;

import br.udesc.ceavi.ppr.projeto.entidade.funcionario.Funcionario;
import br.udesc.ceavi.ppr.projeto.entidade.funcionario.StatusFuncionario;

public class Cozinheiro extends Funcionario {

	public Cozinheiro(String nome, String email, String telefone) {
		super(nome, email, telefone, StatusFuncionario.PRESENTE_DISPONIVEL);
		// TODO Auto-generated constructor stub
	}

}
