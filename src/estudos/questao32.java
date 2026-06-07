package estudos;

import java.util.Scanner;

public class questao32 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int contPrimos = 0;
		int contPar = 0;
		int contImpar = 0;
		int contPerfeitos = 0;
		int maior = Integer.MIN_VALUE;
		
		while (true) {
			System.out.println("Informe um valor positivo (ou negativo para encerrar): ");
			int num = s.nextInt();
			
			if (num < 0) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			if (verificaPrimo(num)) {
				contPrimos++;
			}
			
			contPar += verificaPar(num);
			contImpar += verificaImpar(num);
			contPerfeitos += verificaPerfeitos(num);
			maior = verificaMaior(num, maior);

		}
		
		System.out.println("A quantidade de primos informados foi " + contPrimos);
		System.out.println("A quantidade de pares informados foi " + contPar);
		System.out.println("A quantidade de ímpares informados foi " + contImpar);
		System.out.println("A quantidade de perfeitos informados foi " + contPerfeitos);
		System.out.println("O maior número informado foi " + maior);


	}
	
	public static boolean verificaPrimo (int num) {
		if (num < 2) {
			return false;
		}
		
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				return false;
			}
		}
		return true;
	}
	
	public static int verificaPar (int num) { 
		int contPar = 0;
		
		if (num % 2 == 0) {
			contPar++;
		}
		
		return contPar;
	}
	
	public static int verificaImpar (int num) { 
		int contImpar = 0;
		
		if (num % 2 != 0) {
			contImpar++;
		}
		
		return contImpar;
	}
	
	public static int verificaPerfeitos (int num) { 
		int soma = 0;
		int contPerfeitos = 0;
		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				soma += i;
			}
		}
		
		if (soma == num) {
			contPerfeitos++;
		}
		
		return contPerfeitos;
	}
	
	public static int verificaMaior (int num, int maior) { 
		
		if (num > maior) {
			maior = num;
		}
		
		return maior;
	}

}
