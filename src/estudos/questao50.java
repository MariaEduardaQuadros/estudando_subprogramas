package estudos;

import java.util.Scanner;

public class questao50 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int n = 5;
		
		numeroSecreto (n);
	}
	
	public static void numeroSecreto (int n) {
		Scanner s = new Scanner(System.in);
		
		int contTentativas = 0;
		
		while (true) {
			System.out.println("Digite um número: ");
			int tentativa = s.nextInt();
			if (tentativa == n) {
				System.out.println("Você encontrou o número secreto!");
				contTentativas++;
				break;
			} else if (tentativa < n) {
				System.out.println("Número incorreto. Tente um número maior.");
				contTentativas++;
			} else {
				System.out.println("Número incorreto. Tente um número menor.");
				contTentativas++;
			}			
		}
		
		if (contTentativas == 1) {
			System.out.println("Parabéns! Você acertou na primeira tentaiva.");
		} else {
			System.out.println("Você acertou com " + contTentativas + " tentativas.");
		}
	}
}
