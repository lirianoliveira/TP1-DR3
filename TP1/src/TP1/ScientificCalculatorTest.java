package TP1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScientificCalculatorTest {

		
private ScientificCalculator calculadora;
	
	// TESTE OPERAÇÕES 
	@BeforeEach
	public void Calc() {
	calculadora = new ScientificCalculator ();

	}
	
	@Test
	public void testAdicaoCorreto() {
	
		
		int resultado = (int) calculadora.add(2,3);
		
		assertEquals(5, resultado);
		
	}
	
	@Test
	public void testSubtracaoCorreto() {
		
		int resultado = (int) calculadora.subtract(5,2); //execution 
		
		assertEquals(3, resultado);  //assertion
		
	}
	
	// TESTE RAIZ QUADRADA
	
	@Test
	public void testRaizQuadradaPositivo  () {
		double numero = 9;
		double resultado = calculadora.squareRoot(numero);
		
		assertEquals(3, resultado, 0.0001);
		
		
	}
	@Test
	public void testRaizQuadradaNegativa  () {
		IllegalArgumentException verificar = assertThrows(
				IllegalArgumentException.class, () -> calculadora.squareRoot(-9));
		
	}
	
	//TESTE DE ERRO
	@Test
	public void testNaoDivisaoPorZeroDeveTerExecao() {
		IllegalArgumentException verificar = assertThrows(
				IllegalArgumentException.class, () -> calculadora.divide(3,0));
		
	}
	
	
	//TESTE TRIGONOMÉTRICOS 
	
	@Test 
	public void VerificarRetornolog() {
		assertEquals(Math.log(1),calculadora.log(1), 0.0001);
		assertEquals(Math.log(2),calculadora.log(2), 0.0001);
		
	}
	
	@Test 
	public void testSinAngulosValidos() {
		assertEquals(Math.sin(Math.toRadians(0)), calculadora.sin(0), 0.0001);
		assertEquals(Math.sin(Math.toRadians(90)), calculadora.sin(90), 0.0001);
		
	}

}

