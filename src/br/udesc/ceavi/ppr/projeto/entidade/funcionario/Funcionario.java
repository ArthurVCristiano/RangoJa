package br.udesc.ceavi.ppr.projeto.entidade.funcionario;

import java.math.BigDecimal;

import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;
import br.udesc.ceavi.ppr.projeto.entidade.usuario.Usuario;

public abstract class Funcionario extends Usuario {

	protected BigDecimal salario;
	protected StatusFuncionario status;
	protected Restaurante restaurante;
	
	public Funcionario(String nome, String email, String telefone, StatusFuncionario status, Restaurante restaurante) {
		super(nome, email, telefone);
		this.status = status;
		this.restaurante = restaurante;
	}

	public StatusFuncionario getStatus() {
		return status;
	}

	public Restaurante getRestaurante() {
		return restaurante;
	}

}
