package estudos;

import java.util.Scanner;

public class questao08 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int valor = s.nextInt();
		
		boolean result = verifica(valor);
		
		if (result == false) {
			System.out.println("O valor " + valor + " é negativo.");
		} else {
			System.out.println("O valor " + valor + " é positivo.");
		}

	}
	
	public static boolean verifica(int valor) {
		if (valor < 0) {
			return false;
		} else {
			return true;
		}
	}
}
