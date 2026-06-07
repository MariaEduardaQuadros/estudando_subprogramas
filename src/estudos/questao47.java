package estudos;

import java.util.Scanner;

public class questao47 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um número: ");
		int n = s.nextInt();
		
		if (ehPerfeito(n)) {
			System.out.println("O número " + n + " é perfeito.");
		} else {
			System.out.println("O número " + n + " não é perfeito.");
		}
	}
	
	public static boolean ehPerfeito(int n) {
	    int soma = 0;
	    String divisores = "";
	    for (int i = 1; i < n; i++) {
	        if (n % i == 0) {
	            soma += i;
	            divisores += i + " ";
	        }
	    }

	    if (n == soma) {
	        System.out.println("Divisores: " + divisores);
	        return true;
	    } else {
	        return false;
	    }
	}
}
