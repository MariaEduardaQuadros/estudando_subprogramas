package estudos;

import java.util.Scanner;

public class questao04 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o valor de a: ");
		int a = s.nextInt();
		
		System.out.println("Informe o valor de b: ");
		int b = s.nextInt();
		
		System.out.println("Informe o valor de c: ");
		int c = s.nextInt();
		
		double result = somaRaizes(a, b, c);
		
		if (result == -1) {
			System.out.println("O delta é negativo, não existindo raízes reais.");
		} else {
			System.out.println("A soma das raízes é " + result);
		}

	}
	
	public static double somaRaizes (int a, int b, int c) {
		double delta = Math.pow(b, 2) - (4 * a * c);
		
		if (delta < 0) {
			return -1;
			
		} else {
			double primeiraRaiz = (-b - Math.sqrt(delta)) / (2 * a);
			double segundaRaiz = (-b + Math.sqrt(delta)) / (2 * a);
			double somaRaizes = primeiraRaiz + segundaRaiz;
			
			return somaRaizes;
		}
	}
}
