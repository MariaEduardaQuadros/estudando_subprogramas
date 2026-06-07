package estudos;

import java.util.Scanner;

public class questao22 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int valor = s.nextInt();
		
		int result = calcula(valor);
		System.out.println("A quantidade de números pares entre " + valor + " e 1, é " + result);

	}
	
	public static int calcula (int valor) {
		int cont = 0;
		for (int i = 1; i <= valor; i++) {
			if (i % 2 == 0) {
				cont++;
			}
		}
		
		return cont;
	}

}
