package estudos;

import java.util.Scanner;

public class questao63 {

	public static void main(String[] args) {
		calculaCPF();
	}
	
	public static void calculaCPF () {
		Scanner s = new Scanner (System.in);
		
		while (true) {
			System.out.println("Informe um número de CPF: ");
			long cpf = s.nextLong();
			
			int cont = 0;
			long temp = cpf;
			
			while (temp > 0) {
				temp = temp /10;
				cont++;
			}
			
			if (cont == 11) {
			    System.out.println("CPF Válido");
			    break;
			} else {
			    System.out.println("CPF inválido, tente novamente.");
			}
		}
	}
}
