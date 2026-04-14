package model.entities;

import model.enums.Months;

public class Sales {

	private String seller;
	private Months month;
	private Double valor;

	public Sales(String seller, Months month, Double valor) {
		this.seller = seller;
		this.month = month;
		this.valor = valor;
	}

	public String getSeller() {
		return seller;
	}

	public void setSeller(String seller) {
		this.seller = seller;
	}

	public Months getMonth() {
		return month;
	}

	public void setMonth(Months month) {
		this.month = month;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

}
