package estudos;

import java.util.Scanner;

public class questao24 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int valor = s.nextInt();
		
		int result = multiplos(valor);
		System.out.println("A quantide de múltiplos é " + result);

	}
	
	public static int multiplos(int valor) {
		int cont = 0;
		
		for(int i = 1; i <= valor; i++) {
			if (i % 3 == 0) {
				cont++;
			}
		}
		
		return cont;
	}

}
