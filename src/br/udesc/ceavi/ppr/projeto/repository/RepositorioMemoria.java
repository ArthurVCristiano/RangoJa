package br.udesc.ceavi.ppr.projeto.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

// Repositório em memória (os dados do projeto não vão para banco).
public class RepositorioMemoria<T> implements RepositoryMockInterface<T> {

	private final List<T> objetos = new ArrayList<>();

	@Override
	public void save(T objeto) {
		objetos.add(objeto);
	}

	@Override
	public void update(T objeto) {
		int indice = objetos.indexOf(objeto);
		if (indice < 0) {
			throw new NoSuchElementException("Objeto não encontrado no repositório.");
		}
		objetos.set(indice, objeto);
	}

	@Override
	public List<T> get() {
		return Collections.unmodifiableList(objetos);
	}

	@Override
	public void delete(T objeto) {
		objetos.remove(objeto);
	}
}
