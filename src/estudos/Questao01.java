package estudos;

import java.util.Scanner;

import java.text.DecimalFormat;

public class Questao01 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("#0.00");
		
		System.out.println("Qual o valor do raio? ");
		double raio = s.nextDouble();
		
		double result = calcula(raio);
		System.out.println("O volume da esfera é " + df.format(result));

	}

	public static double calcula (double raio) {
		
		double calcula = (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);
		return calcula;
	}
}
