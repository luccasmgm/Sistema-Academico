package br.fatec.sistemaacademico.model;

public class Aluno {

	private long matriculaId;
	private int numeroResidencia, idFormacao;
	private String nomeEstudante, telefoneCelular, dataNascimento, registroCpf, enderecoEmail, logradouro, codigoPostal, municipio, provinciaEstado, siglaUf;

	public Aluno() {
	}

	public Aluno(long matriculaId, String nomeEstudante, String telefoneCelular, String dataNascimento, String registroCpf, String enderecoEmail, String logradouro,
			int numeroResidencia, String codigoPostal, String municipio, String provinciaEstado, String siglaUf, int idFormacao) {
		this.matriculaId = matriculaId;
		this.nomeEstudante = nomeEstudante;
		this.telefoneCelular = telefoneCelular;
		this.dataNascimento = dataNascimento;
		this.registroCpf = registroCpf;
		this.enderecoEmail = enderecoEmail;
		this.logradouro = logradouro;
		this.numeroResidencia = numeroResidencia;
		this.codigoPostal = codigoPostal;
		this.municipio = municipio;
		this.provinciaEstado = provinciaEstado;
		this.siglaUf = siglaUf;
		this.idFormacao = idFormacao;
	}

	public long getMatriculaId() {
		return matriculaId;
	}

	public void setMatriculaId(long matriculaId) {
		this.matriculaId = matriculaId;
	}

	public int getNumeroResidencia() {
		return numeroResidencia;
	}

	public void setNumeroResidencia(int numeroResidencia) {
		this.numeroResidencia = numeroResidencia;
	}

	public int getIdFormacao() {
		return idFormacao;
	}

	public void setIdFormacao(int idFormacao) {
		this.idFormacao = idFormacao;
	}

	public String getNomeEstudante() {
		return nomeEstudante;
	}

	public void setNomeEstudante(String nomeEstudante) {
		this.nomeEstudante = nomeEstudante;
	}

	public String getTelefoneCelular() {
		return telefoneCelular;
	}

	public void setTelefoneCelular(String telefoneCelular) {
		this.telefoneCelular = telefoneCelular;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getRegistroCpf() {
		return registroCpf;
	}

	public void setRegistroCpf(String registroCpf) {
		this.registroCpf = registroCpf;
	}

	public String getEnderecoEmail() {
		return enderecoEmail;
	}

	public void setEnderecoEmail(String enderecoEmail) {
		this.enderecoEmail = enderecoEmail;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getProvinciaEstado() {
		return provinciaEstado;
	}

	public void setProvinciaEstado(String provinciaEstado) {
		this.provinciaEstado = provinciaEstado;
	}

	public String getSiglaUf() {
		return siglaUf;
	}

	public void setSiglaUf(String siglaUf) {
		this.siglaUf = siglaUf;
	}
}