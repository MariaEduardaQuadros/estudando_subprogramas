package estudos;

import java.util.Scanner;

public class questao11 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o sexo: [F] [M]");
		String sexo = s.next();
		
		System.out.println("Informe a altura: ");
		double alt = s.nextDouble();
		
		double result = calcula(sexo, alt);
		
		if(result == -1) {
			System.out.println("Informe um sexo válido.");
		} else {
			System.out.println("O peso ideal é " + result);
		}

	}
	
	public static double calcula(String sexo, double alt) {
		if (sexo.equalsIgnoreCase("M")) {
			double pesoIdeal = (72.7 * alt) - 58;
			return pesoIdeal;
		} else if (sexo.equalsIgnoreCase("F")) {
			double pesoIdeal = (62.1 * alt) - 44.7;
			return pesoIdeal;
		} else {
			return -1;
		}
	}
}
