package estudos;

import java.util.Scanner;

public class questao28 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe um valor em segundos: ");
		int segundos = s.nextInt();
		
		String result = converteTempo(segundos);
		System.out.println(result);

	}
	
	public static String converteTempo(int segundos) {
		int horas = segundos / 3600;
		int restoHoras = segundos % 3600;
		int minutos = restoHoras / 60;
		int sec = restoHoras % 60;
		
		return horas + "h " + minutos + "min " + sec + "s ";
	}
}
