package br.fatec.sistemaacademico.model;

public class CursoDisciplina {

	private int idGeral;
	private int codigoFormacao;
	private int codigoMateria;
	private int periodoLetivo;
	private Disciplina materia;

	public CursoDisciplina() {

	}

	public CursoDisciplina(int codigoFormacao, int codigoMateria, int periodoLetivo) {
		this.codigoFormacao = codigoFormacao;
		this.codigoMateria = codigoMateria;
		this.periodoLetivo = periodoLetivo;
	}

	public int getIdGeral() {
		return idGeral;
	}

	public void setIdGeral(int idGeral) {
		this.idGeral = idGeral;
	}

	public int getCodigoFormacao() {
		return codigoFormacao;
	}

	public void setCodigoFormacao(int codigoFormacao) {
		this.codigoFormacao = codigoFormacao;
	}

	public int getCodigoMateria() {
		return codigoMateria;
	}

	public void setCodigoMateria(int codigoMateria) {
		this.codigoMateria = codigoMateria;
	}

	public int getPeriodoLetivo() {
		return periodoLetivo;
	}

	public void setPeriodoLetivo(int periodoLetivo) {
		this.periodoLetivo = periodoLetivo;
	}

	public Disciplina getMateria() {
		return materia;
	}

	public void setMateria(Disciplina materia) {
		this.materia = materia;
	}

	@Override
	public String toString() {
		return materia.getTituloMateria();
	}
}