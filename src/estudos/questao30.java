package estudos;

import java.util.Scanner;

public class questao30 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		int totalPar = 0;
		int totalImpar = 0;
		int totalPrimo = 0;

		while (true) {

			System.out.println("Informe um valor (ou um valor negativo para encerrar): ");
			int valor = s.nextInt();

			if (valor < 0) {
				System.out.println("Programa encerrado.");
				break;
			}

			totalPar += verificaPar(valor);
			totalImpar += verificaImpar(valor);

			if (verificaPrimo(valor)) {
				totalPrimo++;
			}
		}

		System.out.println("A quantidade de números pares informados foi " + totalPar);
		System.out.println("A quantidade de números ímpares informados foi " + totalImpar);
		System.out.println("A quantidade de números primos informados foi " + totalPrimo);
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