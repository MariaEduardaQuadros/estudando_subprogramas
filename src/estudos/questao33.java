package estudos;

import java.util.Scanner;

public class questao33 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		while (true) {
			System.out.println("Informe o nome de um aluno (ou fim para encerrar): ");
			String nome = s.next();
			
			if(nome.equalsIgnoreCase("fim")) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			System.out.println("Informe a primeira nota: ");
			double n1 = s.nextDouble();
			
			System.out.println("Informe a segunda nota: ");
			double n2 = s.nextDouble();
			
			System.out.println("Informe a terceira nota: ");
			double n3 = s.nextDouble();
			
			System.out.println("Informe o tipo de média que deseja calcular A = aritmética ou P = ponderada: ");
			String tipo = s.next();
			
			double media = calculaMedia(n1, n2, n3, tipo);
			
			String letra = conceito(media);
			
			System.out.println("Aluno: " + nome);
			System.out.println("Média: " + media);
			System.out.println("Conceito: " + letra);
			if (media < 7) {
				System.out.println("Aluno reprovado.");
			} else {
				System.out.println("Aluno aprovado.");
			}
		}
	}
	
	public static double calculaMedia (double n1, double n2, double n3, String tipo) {
		Scanner s = new Scanner(System.in);
		
		if (tipo.equalsIgnoreCase("A")) {
			double media = (n1 + n2 + n3) / 3;
			return media;
		} else if (tipo.equalsIgnoreCase("P")) {
			System.out.println("Informe o peso da primeira nota: ");
			double p1 = s.nextDouble();
			
			System.out.println("Informe o peso da segunda nota: ");
			double p2 = s.nextDouble();
			
			System.out.println("Informe o peso da terceira nota: ");
			double p3 = s.nextDouble();
			
			double media = ((n1 * p1) + (n2 * p2) + (n3 * p3)) / (p1 + p2 + p3);
			return media;
		} else {
			return -1;
		}
	}
	
	public static String conceito (double media) {
		if (media >= 9) {
			return "A";
		} else if (media >= 7) {
			return "B";
		} else if (media >= 5) {
			return "C";
		} else {
			return "D";
		} 
	}
}
