package estudos;

import java.util.Scanner;

public class questao18 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int num = s.nextInt();
		
		String result = verifica(num);
		
		if (result.equals("I")) {
			System.out.println("Não é um número perfeito.");
		} else {
			System.out.println("É um número perfeito.");
			System.out.println("Sua lista de divisores é: " + result);
		}
	}
	
	public static String verifica (int num) {
		
		int soma = 0;
		String lista = "";
		
		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				soma += i;
				lista += i  + " ";
			}
		}
		
		if (soma == num) {
			return lista;
		} else {
			return "I";
		}
	}
}
