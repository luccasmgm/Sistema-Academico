package br.fatec.sistemaacademico.model;

public class Campus {

	private int codigoPolo, numeroPolo;
	private String nomePolo, logradouroPolo, cepPolo, municipioPolo, estadoPolo, ufPolo;

	public Campus() {

	}

	public Campus(int codigoPolo, String nomePolo, String logradouroPolo, String cepPolo, String municipioPolo, String estadoPolo, String ufPolo,
			int numeroPolo) {
		this.codigoPolo = codigoPolo;
		this.nomePolo = nomePolo;
		this.logradouroPolo = logradouroPolo;
		this.cepPolo = cepPolo;
		this.municipioPolo = municipioPolo;
		this.estadoPolo = estadoPolo;
		this.ufPolo = ufPolo;
		this.numeroPolo = numeroPolo;
	}

	public int getCodigoPolo() {
		return codigoPolo;
	}

	public void setCodigoPolo(int codigoPolo) {
		this.codigoPolo = codigoPolo;
	}

	public int getNumeroPolo() {
		return numeroPolo;
	}

	public void setNumeroPolo(int numeroPolo) {
		this.numeroPolo = numeroPolo;
	}

	public String getNomePolo() {
		return nomePolo;
	}

	public void setNomePolo(String nomePolo) {
		this.nomePolo = nomePolo;
	}

	public String getLogradouroPolo() {
		return logradouroPolo;
	}

	public void setLogradouroPolo(String logradouroPolo) {
		this.logradouroPolo = logradouroPolo;
	}

	public String getCepPolo() {
		return cepPolo;
	}

	public void setCepPolo(String cepPolo) {
		this.cepPolo = cepPolo;
	}

	public String getMunicipioPolo() {
		return municipioPolo;
	}

	public void setMunicipioPolo(String municipioPolo) {
		this.municipioPolo = municipioPolo;
	}

	public String getEstadoPolo() {
		return estadoPolo;
	}

	public void setEstadoPolo(String estadoPolo) {
		this.estadoPolo = estadoPolo;
	}

	public String getUfPolo() {
		return ufPolo;
	}

	public void setUfPolo(String ufPolo) {
		this.ufPolo = ufPolo;
	}

	@Override
	public String toString() {
		return nomePolo;
	}
}