package estudos;

import java.util.Scanner;

public class questao42 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o coeficiente a: ");
		double a = s.nextDouble();
		
		System.out.println("Informe o coeficiente b: ");
		double b = s.nextDouble();
		
		System.out.println("Informe o coeficiente c: ");
		double c = s.nextDouble();
		
		System.out.println(bhaskara(a, b, c));
	}
	
	public static String bhaskara(double a, double b, double c) {
		double delta = Math.pow(b, 2) - (4 * a * c);
		
		if (delta < 0) {
			return "Raíz negativa.";
		}
		
		double x1 = (-b + Math.sqrt(delta)) / (2 * a);
		double x2 = (-b - Math.sqrt(delta)) / (2 * a);
		
		double soma = x1 + x2;
		
		return "A soma das raízes é " + soma;
	}
}
