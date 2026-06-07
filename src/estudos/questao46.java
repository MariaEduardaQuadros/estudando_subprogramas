package estudos;

import java.util.Scanner;

import java.text.DecimalFormat;

public class questao46 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("#0.00");
		
		System.out.println("Informe a altura: ");
		double alt = s.nextDouble();
		
		System.out.println("Informe o sexo: [F] Feminino [M] Masculino ");
		char sexo = s.next().charAt(0);
		
		if (pesoIdeal(alt,sexo) == -1) {
			System.out.println("Opção incorreta.");
		} else {
			System.out.println("O peso ideal é " + df.format(pesoIdeal(alt,sexo)));
		}
	}
	
	public static double pesoIdeal(double alt, char sexo) {
		if (sexo == 'M' || sexo == 'm') {
			double pesoIdeal = (72.7 * alt) - 58;
			return pesoIdeal;
		} else if (sexo == 'F' || sexo == 'f') {
			double pesoIdeal = (62.1 * alt) - 44.7;
			return pesoIdeal;
		} else {
			return -1;
		}
	}
}
