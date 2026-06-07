package estudos;

import java.util.Scanner;

public class questao16 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor: ");
		int num = s.nextInt();
		
		double result = calcula(num);
		
		System.out.println("O valor de S para o número " + num + " é " + result);

	}
	
	public static double calcula(int num) {
		double s = 1;
		int fatorial = 1;
		
		for(int i = 1; i <= num; i++) {
			fatorial *= i;
			s += 1.0/fatorial;
		}
		
		return s;
	}
}