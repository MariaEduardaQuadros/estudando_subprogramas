package estudos;

import java.util.Scanner;

public class questao43 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe a quantidade de segundos: ");
		int totalSeg = s.nextInt();
		
		converteSegundos(totalSeg);
	}
	
	public static void converteSegundos(int totalSeg) {
		int horas = totalSeg / 3600;
		int restoHoras = totalSeg % 3600;
		int minutos = restoHoras / 60;
		int segundos = restoHoras % 60;
		
		System.out.println(horas + "h " + minutos + "m " + segundos + "s ");
	}
}
