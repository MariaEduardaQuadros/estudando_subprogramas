package estudos;

import java.util.Scanner;

public class questao14 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		System.out.println("Informe um valor: ");
		int num = s.nextInt();

		String result = tabuada(num);

		System.out.println(result);

	}

	public static String tabuada(int num) {

		String valor = "";

		for (int i = 1; i <= num; i++) {
			int calcula = num * i;

			valor += i + " X " + num + " = " + calcula + "\n";
		}

		return valor;
	}
}

