package estudos;

import java.util.Scanner;

public class questao09 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int valor = s.nextInt();
		
		boolean result = verifica(valor);
		
		if (result == false) {
			System.out.println("O valor " + valor + " é ímpar.");
		} else {
			System.out.println("O valor " + valor + " é par.");
		}
	}
	
	public static boolean verifica(int valor) {
		
		if (valor % 2 == 0) {
			return true;
		} else {
			return false;
		}
	}
}
