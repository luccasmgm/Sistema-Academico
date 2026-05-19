package br.fatec.sistemaacademico.model;

public class AlunoDisciplina {

	private int idGeral;
	private int matriculaId;
	private int codigoGrade;

	public AlunoDisciplina() {

	}

	public AlunoDisciplina(int idGeral, int matriculaId, int codigoGrade) {
		this.idGeral = idGeral;
		this.matriculaId = matriculaId;
		this.codigoGrade = codigoGrade;
	}

	public int getIdGeral() {
		return idGeral;
	}

	public void setIdGeral(int idGeral) {
		this.idGeral = idGeral;
	}

	public int getMatriculaId() {
		return matriculaId;
	}

	public void setMatriculaId(int matriculaId) {
		this.matriculaId = matriculaId;
	}

	public int getCodigoGrade() {
		return codigoGrade;
	}

	public void setCodigoGrade(int codigoGrade) {
		this.codigoGrade = codigoGrade;
	}
}