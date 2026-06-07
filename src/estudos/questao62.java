package estudos;

import java.util.Scanner;

public class questao62 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o valor em R$: ");
		double capital = s.nextDouble();
		
		System.out.println("Informe a taxa em %: ");
		double taxa = s.nextDouble();
		
		System.out.println("Capital Inicial (em reais): " + capital);
		System.out.println("Taxa mensal (em porcentagem): " + taxa);
		System.out.println("Capital final  (em reais): " + jurosCompostos(capital,taxa));
		System.out.println("Tempo  (em meses): " + tempo(capital,taxa));
	}
	
	public static double jurosCompostos(double capital, double taxa) {
		
		double meta = capital * 2;
		
		while (capital < meta) {
			capital = capital + (capital * taxa / 100);
		}
		
		return meta;
	}
	
	public static double tempo(double capital, double taxa) {
		
		double meta = capital * 2;
		int contTempo = 0;
		
		while (capital < meta) {
			capital = capital + (capital * taxa / 100);
			contTempo++;
		}
		
		return contTempo;
	}
}
