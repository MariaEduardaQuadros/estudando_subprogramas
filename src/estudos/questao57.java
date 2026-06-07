package estudos;

import java.util.Scanner;

public class questao57 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor");
		int n = s.nextInt();
		
		System.out.println("Quantidade: " + calcula(n));

	}
	
	public static int calcula (int n) { 
		int cont = 0;
		
		for (int i = 1; i <= n; i++) {
			if (i % 2 == 0 && i % 5 == 0) {
				cont++;
			}
		}
		
		return cont;
	}
}
