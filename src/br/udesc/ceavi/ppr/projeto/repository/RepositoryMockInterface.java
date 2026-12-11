package br.udesc.ceavi.ppr.projeto.repository;

import java.util.ArrayList;

public interface RepositoryMockInterface {
	
	public void save(Object objeto); 
	public void update(Object objeto);
	public ArrayList<Object> get();
	public void delete(Object objeto);
}
