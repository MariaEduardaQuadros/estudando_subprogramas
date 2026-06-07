package estudos;

import java.util.Scanner;

public class questao70 {
	
	public static int contA = 0;
	public static int contB = 0;
	public static int contC = 0;
	public static int contD = 0;

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		double somaNotas = 0;
		int contTotal = 0;
		
		double maiorNota = Integer.MIN_VALUE;
		double menorNota = Integer.MAX_VALUE;
		
		while (true) {
			System.out.println("Deseja inserir uma nota? [1] Sim [2] Não");
			int op = s.nextInt();
			
			if (op == 1) {
				System.out.println("Informe uma nota: ");
				double n = s.nextDouble();
				
				String conceito = classifica(n);
				
				if (n < 0 || n > 10) {
					System.out.println("O intervalo de notas deve ser entre 0 e 10");
				} else {
					
					somaNotas += n;
					
					if (maiorNota < n) {
						maiorNota = n;
					}
					
					if (menorNota > n) {
						menorNota = n;
					}
					if (conceito.equals("A")) {
						contA++;
					}
					
					if (conceito.equals("B")) {
						contB++;
					}
					
					if (conceito.equals("C")) {
						contC++;
					}
					
					if (conceito.equals("D")) {
						contD++;
					}
					
					System.out.println("Classificação: " + conceito);
					
					contTotal++;
				}
			}
			
			if (op == 2) {
				System.out.println("Programa encerrado.");
				break;
			}
		}
		
		
		System.out.println("Quantidade conceito A: " + contA);
		System.out.println("Quantidade conceito B: " + contB);
		System.out.println("Quantidade conceito C: " + contC);
		System.out.println("Quantidade conceito D: " + contD);
		
		System.out.println("Média geral: " + (somaNotas / contTotal));
		
		System.out.println("Maior nota geral: " + maiorNota);
		System.out.println("Menor nota geral: " + menorNota);
		
	}
	
	public static String classifica (double n) {
		if (n >= 9) {
			return "A";
		} else if (n >= 7) {
			return "B";
		} else if (n >= 5) {
			return "C";
		} else {
			return "D";
		}
	}
}
