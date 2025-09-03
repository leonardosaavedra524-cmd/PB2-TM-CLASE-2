package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MontacargaTest {

	@Test
	public void dadoQueNoExisteUnaCargaAlCrearLaMismaSePuedeObtenerSuPeso() {

		// preparacion
		Double peso = 100.0;
		Carga carga = new Carga(peso);

		// ejecucion
		Double valorObtenido = carga.getPeso();

		// resultado
		Double valorEsperado = 100.0;
		assertEquals(valorEsperado, valorObtenido);

	}

	@Test
	public void dadoQueNoExisteUnMontaCargaAlCrearElMismaSePuedeObtenerSuPesoMaximoPermitido() {

		// preparacion
		Double pesoMaximoPermitido = 1000.0;
		MontaCarga montaCarga = new MontaCarga(pesoMaximoPermitido);

		// ejecucion
		Double valorObtenido = montaCarga.getPeso();

		// resultado
		Double valorEsperado = 1000.0;
		assertEquals(valorEsperado, valorObtenido);

	}

	@Test
	public void dadoQueExisteUnMontaCargaYUnaCargaVerificarQueSePuedeSubirUnaCarga() {
		// preparacion
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Double pesoMaximoPermitido = 1000.0;
		MontaCarga montaCarga = new MontaCarga(pesoMaximoPermitido);

		// ejecucion
		montaCarga.cargar(carga);

		Integer ValorObtenido = montaCarga.obtenerCantidadDeCargas();

		// resultado
		Integer valorEsperado = 1;
		assertEquals(valorEsperado, ValorObtenido);

	}
	
	@Test
	public void dadoQueExisteUnMontaCargaYUnaCargaCuandoSuboLaCargaAlMismoVerificarElPesoCargado() {
		// preparacion
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Carga carga2 = new Carga(200.0);
		Double pesoMaximoPermitido = 1000.0;
		MontaCarga montaCarga = new MontaCarga(pesoMaximoPermitido);

		// ejecucion
		montaCarga.cargar(carga);
		montaCarga.cargar(carga2);

		Double ValorObtenido = montaCarga.obtenerPesoCargado();

		// resultado
		Double valorEsperado = 300.0;
		assertEquals(valorEsperado, ValorObtenido);

	}
	
	
	@Test
	public void dadoQueExisteUnMontaCargaConVariasCargasAlVaciarloObtengoComoPesoCargadoIgualACero() {
		// preparacion
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Carga carga2 = new Carga(200.0);
		Double pesoMaximoPermitido = 1000.0;
		MontaCarga montaCarga = new MontaCarga(pesoMaximoPermitido);

		// ejecucion
		montaCarga.cargar(carga);
		montaCarga.cargar(carga2);
		
		montaCarga.vaciar();

		Double ValorObtenido = montaCarga.obtenerPesoCargado();
		

		// resultado
		Double valorEsperado = 0.0;
		assertEquals(valorEsperado, ValorObtenido);
		
		Integer ValorObtenido2 = montaCarga.obtenerCantidadDeCargas();
		Integer valorEsperado2 = 0;
		assertEquals(valorEsperado2, ValorObtenido2);

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
