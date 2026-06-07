package estudos;

import java.util.Scanner;

public class questao66 {
	
	public static int contPrimos = 0;
	
	public static int maiorPrimo = Integer.MIN_VALUE;

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		while (true) {
			System.out.println("Deseja informar um número? [1] Sim [2] Não");
			int op = s.nextInt();
			
			if (op == 2) {
				System.out.println("Programa encerrado.");
				break;
			} if (op == 1) {
				System.out.println("Informe um número positivo: ");
				int n = s.nextInt();
				if (n < 0) {
					System.out.println("Incorreto - Valor negativo.");
				} else {
					if (ehPrimo(n) != -1) {
						contPrimos++;
						
						if (ehPrimo(n) > maiorPrimo) {
							maiorPrimo = n;
						}
					}
				}
				
			} else {
				System.out.println("Valor incorreto.");
			}
		}
		
		System.out.println("Quantidade de primos: " + contPrimos);
		System.out.println("Maior primo: " + maiorPrimo);

	}
	
	public static int ehPrimo (int n) {
		
		if (n < 2) {
			return -1;
		}
		
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return -1;
			}
		}
		
		return n;
	
	}
}
