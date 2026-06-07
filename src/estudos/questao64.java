package estudos;

import java.util.Scanner;

public class questao64 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor de parada: ");
		int n = s.nextInt();
		
		if (mediaPositivos(n) == 0) {
			System.out.println("Nenhum valor informado.");
		} else {
			System.out.println("Soma: " + mediaPositivos(n));
		}
	}
	
	public static double mediaPositivos(int n) {
		Scanner s = new Scanner(System.in);
		
		double soma = 0;
		int cont = 0;
		int lidos = 0;
		
		while (lidos < n) {
			System.out.println("Informe um valor: ");
			double num = s.nextDouble();
			
			if (num > 0) {
				soma += num;
				cont++;
			}
			
			lidos++;
		}
		
		if (cont == 0) {
			return 0;
		} else {
			double calcula = soma / cont;
			
			return calcula;
		}	
	}
}
