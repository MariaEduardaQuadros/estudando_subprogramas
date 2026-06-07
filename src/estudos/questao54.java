package estudos;

import java.util.Scanner;

public class questao54 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		System.out.println("Informe a base: ");
		int base = s.nextInt();
		
		System.out.println("Informe o expoente: ");
		int exp = s.nextInt();
		
		System.out.println(potencia(base, exp));

	}
	
	public static int potencia (int base, int exp) {
		int calcula = 1;
		
		for (int i = 1; i <= exp; i++) {
			calcula *= base;
		}
		
		return calcula;
	}
}
