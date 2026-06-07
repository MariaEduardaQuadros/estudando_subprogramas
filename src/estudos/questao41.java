package estudos;

import java.util.Scanner;

public class questao41 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		System.out.println("Informe um valor inteiro positivo");
		int n = s.nextInt();
		
		if (n < 0) {
			System.out.println("O valor deve ser um inteiro positivo");
		} else if (ehPrimo(n)){
			System.out.println("O número " + n + " é primo.");
		} else {
			System.out.println("O número " + n + " não é primo.");
		}

	}
	
	public static boolean ehPrimo(int n) {
		if (n < 2) {
			return false;
		}
		
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		
		return true;
	}
}
