package estudos;

import java.util.Scanner;

public class questao19 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe a massa inicial: ");
		double massaInicial = s.nextInt();
		
		System.out.println("A massa inicial é " + massaInicial);
		
		double massaFinal = calcula_MassaFinal(massaInicial);
		System.out.println("A massa final é " + massaFinal);
		
		String result = tempo(massaInicial);
		System.out.println(result);
	}
	
	public static int calcula_Tempo (double massaInicial) {
		
		int contTempo = 0;
		
		while (massaInicial > 0.5) {
			double massa = massaInicial / 2.0;
			massaInicial = massa;
			contTempo += 50; 
		}
		
		return contTempo;		
	}
	
	public static double calcula_MassaFinal (double massaInicial) {
		
		int contTempo = 0;
		double massaFinal = massaInicial;
		
		while (massaFinal > 0.5) {
		    massaFinal = massaFinal / 2.0;
		    contTempo += 50;
		}
		
		return massaFinal;		
	}
	
	public static String tempo (double massaInicial) {
		int result = calcula_Tempo(massaInicial);
		
		int calculaHoras = result / 3600;
		int restoHoras = result % 3600;

		int calculaMinutos = restoHoras / 60;

		int segundos = restoHoras % 60;
		
		String resultado = "O tempo necessário foi: " + calculaHoras + "h" + calculaMinutos + "m" + segundos + "s";
		
		return resultado;
		
	}
}
