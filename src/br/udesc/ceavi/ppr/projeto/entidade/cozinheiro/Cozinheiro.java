package br.udesc.ceavi.ppr.projeto.entidade.cozinheiro;

import br.udesc.ceavi.ppr.projeto.entidade.funcionario.Funcionario;
import br.udesc.ceavi.ppr.projeto.entidade.funcionario.StatusFuncionario;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;

public class Cozinheiro extends Funcionario {

	public Cozinheiro(String nome, String email, String telefone, Restaurante restaurante) {
		super(nome, email, telefone, StatusFuncionario.PRESENTE_DISPONIVEL, restaurante);
		// TODO Auto-generated constructor stub
	}

}
