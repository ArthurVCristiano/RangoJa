package br.udesc.ceavi.ppr.projeto.entidade.restaurante;

import java.util.Collections;
import java.util.List;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Cardapio;
import br.udesc.ceavi.ppr.projeto.entidade.funcionario.Funcionario;
import br.udesc.ceavi.ppr.projeto.entidade.proprietario.Proprietario;

public class Restaurante {
	private Proprietario proprietario;
	private String endereco;
	private String nome;
	private StatusRestaurante status;
	private List<Funcionario> funcionarios;
	private List<Cardapio> cardapios;
	
	public List<Funcionario> getFuncionarios() {
		return funcionarios;
	}
	public void addFuncionario(Funcionario funcionario) {
		this.funcionarios.add(funcionario);
	}	
	public void removeFuncionario(Funcionario funcionario) {
		this.funcionarios.remove(funcionario);
	}
	public List<Cardapio> getCardapios() {
		return Collections.unmodifiableList(cardapios);
	}
	public void addFuncionario(Funcionario funcionario) {
		this.funcionarios.add(funcionario);
	}	
	public void removeFuncionario(Funcionario funcionario) {
		this.funcionarios.remove(funcionario);
	}
	public Proprietario getProprietario() { 
		return proprietario;
	}
	public String getEndereco() {
		return endereco;
	}
	public String getNome() {
		return nome;
	}
	public StatusRestaurante getStatus() {
		return status;
	}
	public void setProprietario(Proprietario proprietario) {
		this.proprietario = proprietario;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setStatus(StatusRestaurante status) {
		this.status = status;
	}
	
	
	
}