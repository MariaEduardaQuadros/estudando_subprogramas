package estudos;

import java.util.Scanner;

public class questao05 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o tempo de duração de um processo em segundos: ");
		int sec = s.nextInt();
		
		String result = calcula(sec);
		System.out.println(result);
		
	}
	
	public static String calcula(int sec) {
		int h = sec / 3600;
		int restoH = sec % 3600;
		int min = restoH / 60;
		int s = restoH % 60;
		
		return h + "h" + min + "min" + s + "s";
	}
}
