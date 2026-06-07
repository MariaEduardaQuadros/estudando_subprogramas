package estudos;

import java.util.Scanner;

public class questao26 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int n = s.nextInt();
		
		boolean result = perfeito(n);
		
		if (result == true) {
			System.out.println("O número " + n + " é perfeito.");
		} else {
			System.out.println("O número " + n + " não é perfeito.");
		}
	}
	
	public static boolean perfeito (int n) {
		int soma = 0;
		
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				soma += i;
			}
		}
		
		if (soma == n) {
			return true;
		} else {
			return false;
		}
	}
}
