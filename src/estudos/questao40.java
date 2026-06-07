package estudos;

import java.util.Scanner;

public class questao40 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe a primeira nota: ");
		double n1 = s.nextDouble();
		
		System.out.println("Informe a segunda nota: ");
		double n2 = s.nextDouble();
		
		System.out.println("Informe a terceira nota: ");
		double n3 = s.nextDouble();
		
		System.out.println("Informe o tipo de média que deseja calcula: [A] Aritmética [P] Ponderada ");
		String tipo = s.next();
		
		if (n1 < 0 || n2 < 0 || n3 < 0 || n1 > 10 || n2 > 10 || n3 > 10) {
			System.out.println("A nota deve ser um valor entre 0 e 10");
		} else if (media(n1,n2,n3,tipo) == -1) {
			System.out.println("Tipo de média inválido.");
		} else {
			System.out.println("A média foi " + media(n1,n2,n3,tipo));
		}
	}
	
	public static double media(double n1, double n2, double n3, String tipo) {
		if (tipo.equalsIgnoreCase("A")) {
			double calculaMedia = (n1 + n2 + n3) / 3.0;
			return calculaMedia;
		} else if (tipo.equalsIgnoreCase("P")) {
			double calculaMedia = ((n1 * 5) + (n2 * 3) + (n3 * 2)) / (5 + 3 + 2);
			return calculaMedia;
		} else {
			return -1;
		}
	}
}
