package estudos;

import java.util.Scanner;

public class questao15 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int num = s.nextInt();
		
		double result = calcula(num);
		
		System.out.println("O valor de S para o número " + num + " é " + result);

	}
	
	public static double calcula(int num) {
		double s = 0;
		
		for(int i = 1; i <= num; i++) {
			s += 1.0/i;
		}
		
		return s;
	}
}
