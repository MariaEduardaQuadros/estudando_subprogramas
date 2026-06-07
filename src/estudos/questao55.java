package estudos;

import java.util.Scanner;

public class questao55 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		System.out.println("Informe o número: ");
		int n = s.nextInt();
		
		tabuada(n);

	}
	
	public static void tabuada (int n) {
		
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + " X " + n + " = " + (n * i));
		}
	}
}
