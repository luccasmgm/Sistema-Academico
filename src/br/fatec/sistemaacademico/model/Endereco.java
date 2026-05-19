package br.fatec.sistemaacademico.model;

public class Endereco {

	private String siglaUf;
	private String municipio;
	private String logradouro;
	private String bairro;
	private String provinciaEstado;

	public String getSiglaUf() {
		return siglaUf;
	}

	public void setSiglaUf(String siglaUf) {
		this.siglaUf = siglaUf;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getProvinciaEstado() {
		return provinciaEstado;
	}

	public void setProvinciaEstado(String provinciaEstado) {
		this.provinciaEstado = provinciaEstado;
	}
}