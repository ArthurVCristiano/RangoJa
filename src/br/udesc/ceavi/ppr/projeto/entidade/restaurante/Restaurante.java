package br.udesc.ceavi.ppr.projeto.entidade.restaurante;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import br.udesc.ceavi.ppr.projeto.entidade.cardapio.Cardapio;
import br.udesc.ceavi.ppr.projeto.entidade.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.entidade.entregador.Entregador;
import br.udesc.ceavi.ppr.projeto.entidade.funcionario.Funcionario;
import br.udesc.ceavi.ppr.projeto.entidade.funcionario.StatusFuncionario;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.proprietario.Proprietario;

public class Restaurante {
	private Proprietario proprietario;
	private String endereco;
	private String nome;
	private StatusRestaurante status;
	private List<Funcionario> funcionarios;
	private List<Cardapio> cardapios;
	private List<Pedido> pedidos;
	
	
	public Restaurante(Proprietario proprietario, String endereco, String nome,
			ArrayList<Funcionario> funcionarios, ArrayList<Cardapio> cardapios, ArrayList<Pedido> pedidos) {
		super();
		this.proprietario = proprietario;
		this.endereco = endereco;
		this.nome = nome;
		this.status = StatusRestaurante.FORA_DE_HORARIO;
		this.funcionarios = funcionarios;
		this.cardapios = cardapios;
		this.pedidos = pedidos;
	}
	
	public Restaurante(Proprietario proprietario, String endereco, String nome, StatusRestaurante status){
		super();
		this.proprietario = proprietario;
		this.endereco = endereco;
		this.nome = nome;
		this.status = status;
		this.funcionarios = new ArrayList<Funcionario>();
		this.cardapios = new ArrayList<Cardapio>();
		this.pedidos = new ArrayList<Pedido>();
	}
	
	public String mostrarInformações() {
		StringBuilder sb = new StringBuilder();
		
		return null;
	}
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
	public void addCardapio(Cardapio cardapio) {
		this.cardapios.add(cardapio);
	}	
	public void removeCardapio(Cardapio cardapio) {
		this.cardapios.remove(cardapio);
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
	
	public String resumo() {
		return nome + " - " + endereco + " (" + status + ")";
	}

	// O restaurante pode ter vários cardápios; os itens são o conjunto de todos eles.
	public Cardapio getCardapioPrincipal() {
		if (cardapios.isEmpty()) {
			cardapios.add(new Cardapio());
		}
		return cardapios.get(0);
	}

	public List<ItemCardapio> getItensCardapio() {
		return cardapios.stream().flatMap(c -> c.getItens().stream()).toList();
	}

	public List<Pedido> getPedidos() {
		return Collections.unmodifiableList(pedidos);
	}

	public void addPedido(Pedido pedido) {
		this.pedidos.add(pedido);
	}

	public Optional<Entregador> buscarEntregadorDisponivel() {
		return funcionarios.stream()
				.filter(f -> f instanceof Entregador && f.getStatus() == StatusFuncionario.PRESENTE_DISPONIVEL)
				.map(f -> (Entregador) f)
				.findFirst();
	}

	public class RestauranteBuilder{
		
	}
	
}