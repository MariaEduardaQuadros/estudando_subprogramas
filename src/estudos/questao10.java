package estudos;

import java.util.Scanner;

public class questao10 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe sua média final: ");
		double media = s.nextDouble();
		
		String result = calcula(media);
		
		if (result.equals("A")) {
			System.out.println("O conceito da sua média final foi A.");
		} else if (result.equals("B")) {
			System.out.println("O conceito da sua média final foi B.");
		} else if (result.equals("C")) {
			System.out.println("O conceito da sua média final foi C.");
		} else if (result.equals("D")) {
			System.out.println("O conceito da sua média final foi D.");
		} else {
			System.out.println("Nota inválida.");
		}
	}
	
	public static String calcula(double media) {
		  if (media < 0 || media > 10) {
		        return "I";

		    } else if (media >= 9) {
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