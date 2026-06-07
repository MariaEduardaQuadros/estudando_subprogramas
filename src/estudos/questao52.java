package estudos;

import java.util.Scanner;

public class questao52 {

	public static void main(String[] args) {
		
		int limite = 10;
		
		System.out.println("A quantidade de números informados foi " + soma(limite));
	}
	
	public static int soma (int limite) {
		Scanner s = new Scanner (System.in);
		
		int soma = 0;
		int cont = 0;
		
		while (true) {
			System.out.println("Informe um valor: ");
			int valor = s.nextInt();
			
			cont++;	
			
			soma += valor;
			
			if (soma > limite) {
				break;
			}	
		}

		return cont;
	}
}
