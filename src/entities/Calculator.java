package entities;

public class Calculator {

	private Double n1;
	private Double n2;
	
	public Calculator() {
	}

	public Calculator(Double n1, Double n2) {
		this.n1 = n1;
		this.n2 = n2;
	}

	public Double getN1() {
		return n1;
	}

	public void setN1(Double n1) {
		this.n1 = n1;
	}

	public Double getN2() {
		return n2;
	}

	public void setN2(Double n2) {
		this.n2 = n2;
	}
	
	public double sum(double n1, double n2) {
		return n1 + n2;
	}
	
	public double subtraction(double n1, double n2) {
		return n1 - n2;
	}
	
	public double multiplication(double n1, double n2) {
		return n1 * n2;
	}
	
	public double division(double n1, double n2) {
		if (n2 == 0) {
			throw new ArithmeticException("Não é possível dividir por zero!");
		}
		return n1 / n2;
	}
	
}
