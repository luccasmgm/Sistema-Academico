package br.fatec.sistemaacademico.model;

public class AlunoNotaFalta {

	private int idGeral;
	private int codigoMatriculaMateria;
	private double avaliacao1;
	private double avaliacao2;
	private int quantidadeAusencias;

	public AlunoNotaFalta() {

	}

	public AlunoNotaFalta(int idGeral, int codigoMatriculaMateria, double avaliacao1, double avaliacao2, int quantidadeAusencias) {
		this.idGeral = idGeral;
		this.codigoMatriculaMateria = codigoMatriculaMateria;
		this.avaliacao1 = avaliacao1;
		this.avaliacao2 = avaliacao2;
		this.quantidadeAusencias = quantidadeAusencias;
	}

	public int getIdGeral() {
		return idGeral;
	}

	public void setIdGeral(int idGeral) {
		this.idGeral = idGeral;
	}

	public int getCodigoMatriculaMateria() {
		return codigoMatriculaMateria;
	}

	public void setCodigoMatriculaMateria(int codigoMatriculaMateria) {
		this.codigoMatriculaMateria = codigoMatriculaMateria;
	}

	public double getAvaliacao1() {
		return avaliacao1;
	}

	public void setAvaliacao1(double avaliacao1) {
		this.avaliacao1 = avaliacao1;
	}

	public double getAvaliacao2() {
		return avaliacao2;
	}

	public void setAvaliacao2(double avaliacao2) {
		this.avaliacao2 = avaliacao2;
	}

	public int getQuantidadeAusencias() {
		return quantidadeAusencias;
	}

	public void setQuantidadeAusencias(int quantidadeAusencias) {
		this.quantidadeAusencias = quantidadeAusencias;
	}
}