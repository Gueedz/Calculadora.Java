package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Calculator;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		
		int option;
		
		Calculator calculator = new Calculator();
		
		do {
			
		System.out.println("=====CALCULADORA=====");	
		System.out.println("");
		System.out.println("1 - SOMA");
		System.out.println("2 - SUBTRAÇÃO");
		System.out.println("3 - MULTIPLICAÇÃO");
		System.out.println("4 - DIVISÃO");
		System.out.println("0 - ENCERRAR PROGRAMA");
		System.out.println("");
		System.out.println("Escolha uma opção:");
		System.out.println("");
		
		option = scanner.nextInt();
		System.out.println("");
		
		if (option >= 1 && option <=4) {
			
			System.out.print("Digite um número: ");
			double n1 = scanner.nextDouble();
			
			System.out.print("Digite mais um número: ");
			double n2 = scanner.nextDouble();
			
			try {
			
				double result = 0;
				
				switch (option) {
					case 1: 
						result = calculator.sum(n1, n2);
						break;
					
					case 2: 
						result = calculator.subtraction(n1, n2);
						break;
						
					case 3:
						result = calculator.multiplication(n1, n2);
						break;
						
					case 4:
						result = calculator.division(n1, n2);
			
					}
				
				System.out.println("");
				System.out.printf("Resultado: %.2f\n", result);
				System.out.println("");
				
			} catch (ArithmeticException e) {
				System.out.println(e.getMessage());
				
			}
			
		}
			
		} while (option != 0);
		
		System.out.println("Programa encerrado.");
		
		scanner.close();
	}

}
