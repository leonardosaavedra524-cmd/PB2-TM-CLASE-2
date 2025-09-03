package ar.edu.unlam.dominio;

import java.util.ArrayList;

public class MontaCarga {

	private Double pesoMaximoPermitido;
	private ArrayList<Carga> cargas = new ArrayList<>();

	public MontaCarga(Double pesoMaximoPermitido) {
		// TODO Auto-generated constructor stub
		this.pesoMaximoPermitido = pesoMaximoPermitido;

	}

	public Double getPeso() {
		// TODO Auto-generated method stub
		return this.pesoMaximoPermitido;
	}

	public void cargar(Carga carga) {
		// TODO Auto-generated method stub
		this.cargas.add(carga);
	}

	public Integer obtenerCantidadDeCargas() {
		// TODO Auto-generated method stub
		return this.cargas.size();
	}

	public Double obtenerPesoCargado() {
		Double totalCarga = 0.0;
		for (Carga carga : this.cargas) {
			totalCarga += carga.getPeso();

		}

		return totalCarga;
	}

	public void vaciar() {
		// TODO Auto-generated method stub
		this.cargas.clear();
	}
	
	
	
	
	
	
	
	
	
	
	
}
