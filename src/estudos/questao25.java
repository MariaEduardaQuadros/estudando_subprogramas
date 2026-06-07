package estudos;

import java.util.Scanner;

public class questao25 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int valor = s.nextInt();
		
		int result = calcula(valor);
		System.out.println("A soma dos valores ímpares é " + result);
	}
	
	public static int calcula (int valor) {
		int soma = 0;
		
		for (int i = 1; i <= valor; i++) {
			if (i % 2 != 0) {
				soma += i;
			}
		}
		
		return soma;
	}
}
