package br.aluno.LuizFernando.ListaGenerica;

public class No<T> {
	T dado;
	No<T> proximo;
	
	@Override
	public String toString() {
		return "["+dado+"]";
	}
}
