package estudos;

import java.util.Scanner;

public class questao36 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int contPrimos = 0;
		int contPerfeitos = 0;
		
		int maiorValor = -1;
		
		while (true) {
			System.out.println("Informe um valor inteiro (ou negativo para encerrar): ");
			int valor = s.nextInt();
			
			if (valor < 0) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			if (verificaPrimo(valor)) {
				System.out.println("O número " + valor + " é primo.");
				contPrimos++;
			} else {
				System.out.println("O número " + valor + " não é primo.");
			}
			
			if (verificaPerfeito(valor)) {
				System.out.println("O número " + valor + " é perfeito.");
				contPerfeitos++;
			} else {
				System.out.println("O número " + valor + " não é perfeito.");
			}
			
			if (verificaPar(valor)) {
				System.out.println("O número " + valor + " é par.");
			} else {
				System.out.println("O número " + valor + " é ímpar.");
			}
			
			maiorValor = verificaMaior (valor, maiorValor);
		}
		
		System.out.println("A quantidade de primos foi " + contPrimos);
		System.out.println("A quantidade de perfeitos foi " + contPerfeitos);
		System.out.println("O maior valor informado foi " + maiorValor);
	}
	
	public static boolean verificaPrimo (int valor) {
		if (valor < 2) {
			return false;
		}
		
		for (int i = 2; i < valor; i++) {
			if (valor % i == 0) {
				return false;
			}
		}
		return true;
	}
	
	public static boolean verificaPerfeito (int valor) {
		int soma = 0;
		for (int i = 1; i < valor; i++) {
			if (valor % i == 0) {
				soma += i;
			}
		}
		
		if (soma == valor) {
			return true;
		} else {
			return false;
		}
	}
	
	public static boolean verificaPar (int valor) {
		
		if (valor % 2 == 0) {
			return true;
		}
		
		return false;
	}
	
	public static int verificaMaior (int valor, int maiorValor) {
		if (maiorValor < valor) {
			maiorValor = valor;
		}
		
		return maiorValor;
	}
}
