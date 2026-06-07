package estudos;

import java.util.Scanner;

public class questao58 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor");
		int n = s.nextInt();
		
		System.out.println("Soma: " + (calcula(n)));

	}
	
	public static int calcula (int n) {
		int soma = 0;
		
		for (int i = 1; i <= n; i++) {
			if (i % 3 == 0 || i % 7 == 0) {
				soma += i;
			}
		}
		
		return soma;
	}
}
