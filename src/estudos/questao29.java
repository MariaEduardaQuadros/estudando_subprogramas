package estudos;

import java.util.Scanner;

public class questao29 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o primeiro valor: ");
		double n1 = s.nextDouble();
		
		System.out.println("Informe o segundo valor: ");
		double n2 = s.nextDouble();
		
		System.out.println("Informe o terceiro valor: ");
		double n3 = s.nextDouble();
		
		System.out.println("Informe o tipo de média: [A] Aritmética ou [P] Ponderada ");
		String tipo = s.next();
		
		double result = media(n1, n2, n3, tipo);
		
		System.out.println("A média é " + result);
	}
	
	public static double media(double n1, double n2, double n3, String tipo) {
		if (tipo.equalsIgnoreCase("A")) {
			double calculaMedia = (n1 + n2 + n3) / 3.0;
			return calculaMedia;
		} else {
			double calculaMedia = ((n1 * 5) + (n2 * 3) + (n3 * 2)) / (5 + 3 + 2);
			return calculaMedia;
		}
	}

}
