package estudos;

import java.util.Scanner;

public class Questao02 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Digite a primeira nota: ");
		double n1 = s.nextDouble();
		
		System.out.println("Digite a segunda nota: ");
		double n2 = s.nextDouble();
		
		System.out.println("Digite a terceira nota: ");
		double n3 = s.nextDouble();
		
		System.out.println("Qual média você deseja calcular: [A] Média Aritmétrica [P] Média Ponderada ");
		String tipo = s.next();
		
		double result = calcula(n1, n2, n3, tipo);
		
		if (result == -1) {
			System.out.println("Escolha um tipo de média válida para calcular");
		} else {
			System.out.println("A média das notas é " + result);
		}

	}
	
	public static double calcula (double n1, double n2, double n3, String tipo) {
		if (tipo.equalsIgnoreCase("A")) {
			double calculaMedia = (n1 + n2 + n3) / 3.0;
			return calculaMedia;
		} else if (tipo.equalsIgnoreCase("P")) {
			double calculaMedia = (n1 * 5 + n2 * 3 + n3 * 2) / (5 + 3 + 2);
			return calculaMedia;
		} else {
			return -1;
		}
	}
}
