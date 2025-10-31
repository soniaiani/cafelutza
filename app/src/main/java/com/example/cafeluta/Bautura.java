package com.example.cafeluta;

import java.io.Serializable;

public class Bautura implements Serializable {

	String denumire;
	int Image;
	double pret;
	private int cantitate=0;


	public Bautura(String denumire, double pret, int image) {
		this.denumire = denumire;
		this.pret= pret;
		Image = image;
	}

	public double getPret() {
		return pret;
	}

	public void setPret(double pret) {
		this.pret = pret;
	}

	public int getCantitate() {
		return cantitate;
	}

	public void setCantitate(int cantitate) {
		this.cantitate = cantitate;
	}

	public void cresteCantitate(){
		this.cantitate++;
	}

	public void scadeCantitate(){
		if (this.cantitate>0)
		this.cantitate--;
	}

	public double getSubtotal(){
		return this.pret*this.cantitate;
	}

	public String getDenumire() {
		return denumire;
	}

	public void setDenumire(String denumire) {
		this.denumire = denumire;
	}

	public int getImage() {
		return Image;
	}

	public void setImage(int image) {
		Image = image;
	}
}