package br.udesc.ceavi.ppr.projeto.repository;

import java.util.List;

public interface RepositoryMockInterface<T> {

	public void save(T objeto);
	public void update(T objeto);
	public List<T> get();
	public void delete(T objeto);
}
