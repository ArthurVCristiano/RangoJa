package br.udesc.ceavi.ppr.projeto.repository;

import java.util.List;

import br.udesc.ceavi.ppr.projeto.entidade.cliente.Cliente;
import br.udesc.ceavi.ppr.projeto.entidade.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.entidade.proprietario.Proprietario;
import br.udesc.ceavi.ppr.projeto.entidade.restaurante.Restaurante;

public class RestauranteRepository extends RepositorioMemoria<Restaurante> {

	public List<Restaurante> buscarPorProprietario(Proprietario proprietario) {
		return get().stream().filter(r -> r.getProprietario() == proprietario).toList();
	}

	public List<Pedido> buscarPedidosPorProprietario(Proprietario proprietario) {
		return buscarPorProprietario(proprietario).stream().flatMap(r -> r.getPedidos().stream()).toList();
	}

	public List<Pedido> buscarPedidosPorCliente(Cliente cliente) {
		return get().stream()
				.flatMap(r -> r.getPedidos().stream())
				.filter(p -> p.getCliente() == cliente)
				.toList();
	}
}
