package estudos;

import java.util.Scanner;

public class questao59 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor");
		int n = s.nextInt();
		
		System.out.println("Quantidade de primos: " + (contaPrimos(n)));

	}
	
	public static int contaPrimos(int n) {
	    int contPrimos = 0;

	    for (int j = 2; j <= n; j++) {
	        if (ehPrimo(j)) {
	            contPrimos++;
	        }
	    }

	    return contPrimos;
	}

	public static boolean ehPrimo(int n) {
	    if (n < 2) return false;
	    for (int i = 2; i <= Math.sqrt(n); i++) {
	        if (n % i == 0) return false;
	    }
	    return true;
	}
}
