package estudos;

import java.util.Scanner;

public class questao53 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		System.out.println("Informe um valor inteiro positivo: ");
		int valor = s.nextInt();
		
		System.out.println("A soma dos algarismos é " + soma(valor));

	}
	
	public static int soma (int valor) {
	
	int soma = 0;
	
	while (valor > 0) {
		int ultimoDigito = valor % 10;
		valor = valor / 10;
		soma += ultimoDigito;
	}
	
	return soma;
		
	}
}
