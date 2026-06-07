package estudos;

import java.util.Scanner;

public class questao67 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		int contPerfeitos = 0;
		
		String guarda = "";
		
		int maiorPerfeito = Integer.MIN_VALUE;
		
		while(true) {
			System.out.println("Deseja informar um número? [1] Sim [2] Não");
			int op = s.nextInt();
			
			if (op == 1) {
				System.out.println("Informe um valor positivo: ");
				int num = s.nextInt();
				
				if (num < 0) {
					System.out.println("Valor inválido.");
				} else if (ehPerfeito(num)) {
					System.out.println("Número perfeito.");
					contPerfeitos++;
					guarda += num + " ";
					
						if (maiorPerfeito < num) {
							maiorPerfeito = num;
						}
					
					} else {
					System.out.println("Número não perfeito.");
				}
				
			} else if (op == 2) {
				System.out.println("Programa encerrado.");
				break;
				
			} else {
				System.out.println("Valor inválido.");
			}
		}
		
		System.out.println("Quantidade de perfeitos: " + contPerfeitos);
		System.out.println("Lista de perfeitos: " + guarda);
		System.out.println("Maior perfeito: " + maiorPerfeito);
	}
	
	public static boolean ehPerfeito (int num) {
		int soma = 0;
		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				soma += i;
			}
		}
		
		if (soma == num) {
			return true;
		} else {
			return false;
		}
	}
}
