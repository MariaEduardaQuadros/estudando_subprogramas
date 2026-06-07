package estudos;

import java.util.Scanner;

	public class questao60 {
		public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int n = 0;
		
		while (true) {
			System.out.println("Informe um valor positivo, diferente de 0: ");
			n = s.nextInt();
			
			if (n <= 0) {
				System.out.println("Valor inválido.");
			} 
			
			if (n > 0) {
				break;
			}
		}
		
		contagemRegressiva(n);
	}

	
	public static void contagemRegressiva(int n) {
		while (n >= 1) {
			System.out.println(n);
			  n--;
		}
	}
}
