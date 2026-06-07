package estudos;

import java.util.Scanner;

public class questao61 {

	public static void main(String[] args) {
		int n = 0;
		maiorNumero(n);
	}
	
	public static void maiorNumero (int n) {
		Scanner s = new Scanner(System.in);
		
		int maior = Integer.MIN_VALUE;
		int menor = Integer.MAX_VALUE;
		int segundoMenor = Integer.MAX_VALUE;
		
		while (true) {
			System.out.println("Informe um número (ou 0 para encerrar): ");
			n = s.nextInt();
			
			if (n == 0) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			if (n > maior) {
				maior = n;
			}
			
			if (n < menor) {
				segundoMenor = menor;
				menor = n;
			} else if (n < segundoMenor && n != menor) {
			    segundoMenor = n;
			}
			
		}
			
		System.out.println("Maior número: " + maior);
		System.out.println("Menor número: " + menor);
		System.out.println("Menor número: " + segundoMenor);
	}
}
