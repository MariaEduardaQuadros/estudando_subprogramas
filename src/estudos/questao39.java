package estudos;

import java.util.Scanner;

import java.text.DecimalFormat;

public class questao39 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("#0.00");
		
		System.out.println("Informe o valor do raio: ");
		double raio = s.nextDouble();
		
		if (raio < 0) {
			System.out.println("O raio deve ser positivo.");
		} else {
			double result = volumeEsfera(raio);
			System.out.println("O volume da esfera de raio " + raio + " é " + df.format(result));
		}
	}
	
	public static double volumeEsfera(double raio) {
		double calcula = (4.0/3.0) * Math.PI * Math.pow(raio, 3);
		return calcula;
	}
}
