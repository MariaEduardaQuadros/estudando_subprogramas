package estudos;

import java.util.Scanner;

public class questao48 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um número: ");
		int n = s.nextInt();
		
		System.out.println("A série s resulta em " + serieHarmonica(n));
	}
	
	public static double serieHarmonica(int n) {
		double soma = 0;
		
		for (int i = 1; i <= n; i++) {
			double s = 1.0 / i;
			soma += s;
		}
		
		return soma;
	}
}
