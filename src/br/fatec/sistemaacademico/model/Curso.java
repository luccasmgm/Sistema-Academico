package br.fatec.sistemaacademico.model;

public class Curso {

	private int codigoFormacao, codigoPolo, quantidadeSemestres;
	private String nomeFormacao, turnoAula;

	public Curso() {

	}

	public Curso(int codigoFormacao, int codigoPolo, int quantidadeSemestres, String nomeFormacao, String turnoAula) {
		this.codigoFormacao = codigoFormacao;
		this.codigoPolo = codigoPolo;
		this.quantidadeSemestres = quantidadeSemestres;
		this.nomeFormacao = nomeFormacao;
		this.turnoAula = turnoAula;
	}

	public int getCodigoFormacao() {
		return codigoFormacao;
	}

	public void setCodigoFormacao(int codigoFormacao) {
		this.codigoFormacao = codigoFormacao;
	}

	public int getCodigoPolo() {
		return codigoPolo;
	}

	public void setCodigoPolo(int codigoPolo) {
		this.codigoPolo = codigoPolo;
	}

	public int getQuantidadeSemestres() {
		return quantidadeSemestres;
	}

	public void setQuantidadeSemestres(int quantidadeSemestres) {
		this.quantidadeSemestres = quantidadeSemestres;
	}

	public String getNomeFormacao() {
		return nomeFormacao;
	}

	public void setNomeFormacao(String nomeFormacao) {
		this.nomeFormacao = nomeFormacao;
	}

	public String getTurnoAula() {
		return turnoAula;
	}

	public void setTurnoAula(String turnoAula) {
		this.turnoAula = turnoAula;
	}

	@Override
	public String toString() {
		return nomeFormacao + " - " + turnoAula;
	}
}