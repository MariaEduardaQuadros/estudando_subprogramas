package estudos;

import java.util.Scanner;

public class questao49 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe a massa do material em g: ");
		double massaInicial = s.nextDouble();
		
		int tempo = tempo(massaInicial);
		String tempoConvertido = converteTempo(tempo);
		
		System.out.println("Massa inicial (g): " + massaInicial);
		System.out.println("Massa final (g): " + massaFinal(massaInicial));
		
		System.out.println("Tempo (s): " + tempo);
		System.out.println("Tempo (h/m/s): " + tempoConvertido);
		

	}
	
	public static int tempo(double massaInicial) {
		
		int tempo = 0;
		
		while (massaInicial >= 0.5) {
			double calcula = massaInicial / 2.0;
			massaInicial = calcula;
			tempo += 50;
		}
		
		return tempo;
	}
	
	public static double massaFinal(double massaInicial) {
		
		double calcula = 0;
		
		while (massaInicial >= 0.5) {
			calcula = massaInicial / 2.0;
			massaInicial = calcula;
		}
		
		return calcula;
	}
	
	public static String converteTempo(int tempo) {
		int horas = tempo / 3600;
		int restoHoras = tempo % 3600;
		int minutos = restoHoras / 60;
		int segundos = restoHoras % 60;
		
		return horas + "h " + minutos + "m " + segundos + "s";
	}
}
