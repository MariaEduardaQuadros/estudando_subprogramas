package estudos;

import java.util.Scanner;

public class questao21 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int valor = s.nextInt();
		
		int result = calculaTriplo(valor);
		System.out.println("O triplo de " + valor + " é " + result);
	}
	
	public static int calculaTriplo (int valor) {
		int triplo = valor * 3;
		return triplo;
	}

}
