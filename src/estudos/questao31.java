package estudos;

import java.util.Scanner;

public class questao31 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int verificaPar = 0;
		int verificaImpar = 0;
		int verificaPrimo = 0;
		
		while (true) {
			System.out.println("Informe um valor positivo (ou negativo para encerrar): ");
			int valor = s.nextInt();
			
			if (valor < 0) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			verificaPar += verificaPar(valor);
			verificaImpar += verificaImpar(valor);
			
			if (verificaPrimo(valor)) {
				verificaPrimo++;
			}
		}
		
		System.out.println("A quantidade de números pares é " + verificaPar);
		System.out.println("A quantidade de números ímpares é " + verificaImpar);
		System.out.println("A quantidade de números primos é " + verificaPrimo);

	}
	
	public static int verificaPar(int valor) {
		int contPar = 0;
		
		if (valor % 2 == 0) {
			contPar++;
		}
		
		return contPar;
	}
	
	public static int verificaImpar(int valor) {
		int contImpar = 0;
		
		if (valor % 2 != 0) {
			contImpar++;
		}
		return contImpar;
	}
	
	public static boolean verificaPrimo(int valor) {

	    if (valor < 2) {
	        return false;
	    }

	    for (int i = 2; i < valor; i++) {

	        if (valor % i == 0) {
	            return false;
	        }
	    }

	    return true;
	}
}
