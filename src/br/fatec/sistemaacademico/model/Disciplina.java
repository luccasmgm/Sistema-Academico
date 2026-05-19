package br.fatec.sistemaacademico.model;

public class Disciplina {

	private int codigoMateria;
	private String tituloMateria;

	public Disciplina() {

	}

	public Disciplina(int codigoMateria, String tituloMateria) {
		this.codigoMateria = codigoMateria;
		this.tituloMateria = tituloMateria;
	}

	public int getCodigoMateria() {
		return codigoMateria;
	}

	public void setCodigoMateria(int codigoMateria) {
		this.codigoMateria = codigoMateria;
	}

	public String getTituloMateria() {
		return tituloMateria;
	}

	public void setTituloMateria(String tituloMateria) {
		this.tituloMateria = tituloMateria;
	}

	@Override
	public String toString() {
		return this.tituloMateria;
	}
}