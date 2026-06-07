package estudos;

import java.util.Scanner;

public class Questao03 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor inteiro positivo: ");
		int num = s.nextInt();
		
		String result = verifica(num);
		if (result.equals("N")) {
			System.out.println("O valor digitado deve ser um valor inteiro positivo.");
		} else if (result.equals("F")) {
			System.out.println("O número não é primo.");
		} else {
			System.out.println("O número é primo!");
		}
		
	}
	
	public static String verifica (int num) {
		
		boolean ehPrimo = true;
		
		if (num <= 0) {
			return "N";
			
		} else if (num < 2) {
			ehPrimo = false;
			
			return "F";
		}
		
		for (int i = 2; i < num; i++) {
			if(num % i == 0) {
				ehPrimo = false;
				return "F";
			}
		}
		
		if (ehPrimo) {
			return "V";
		} else {
			return "F";
		}
		
	}
}
