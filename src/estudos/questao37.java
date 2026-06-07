package estudos;

import java.util.Scanner;

public class questao37 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		while (true) {
			System.out.println("Informe o nome do aluno (ou fim para encerrar): ");
			String nome = s.next();
			
			if (nome.equalsIgnoreCase("fim")) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			System.out.println("Informe a primeira nota: ");
			double n1 = s.nextDouble();
			
			System.out.println("Informe a segunda nota: ");
			double n2 = s.nextDouble();
			
			System.out.println("Informe a frequência: ");
			double fq = s.nextDouble();
			
			double media = calculaMedia(n1,n2);
			System.out.println("Aluno: " + nome);
			System.out.println("Média: " + media);
			System.out.println("Frequência: " + fq);
			System.out.println("Situação: " + verifica(media, fq));
		}
	}
	
	public static double calculaMedia (double n1, double n2) {
		double media = (n1 + n2) / 2;
		return media;
	}
	
	public static String verifica (double media, double fq) {
		if (media >= 7 && fq >= 75) {
			return "Aprovado";
		}  else if (media < 5 || fq < 75) {
			return "Reprovado";
		} else if (media >= 5 && media < 7) {
			return "Recuperação";
		}
		
		return "Valores inválidos";
	}
}
