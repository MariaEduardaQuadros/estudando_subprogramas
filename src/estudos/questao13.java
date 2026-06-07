package estudos;

import java.util.Scanner;

public class questao13 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int v1 = s.nextInt();

		int result = calculaFatorial(v1);
		
		System.out.println("O fatorial de " + v1 + " é " + result);
	}
	
	public static int calculaFatorial (int v1) {
		int fatorial = 1;
		
		for (int i = 1; i <= v1; i++) {
			fatorial *= i;
		}
		
		return fatorial;
	}
}
