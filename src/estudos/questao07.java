package estudos;

import java.util.Scanner;

public class questao07 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe a idade do nadador: ");
		int idade = s.nextInt();
		
		String result = categoria(idade);
		if (result.equals("A")) {
			System.out.println("A idade do nadador é " + idade + ", sendo parte da categoria Adulto");
		} else if (result.equals("B")) {
			System.out.println("A idade do nadador é " + idade + ", sendo parte da categoria Juvenil B");
		} else if (result.equals("C")) {
			System.out.println("A idade do nadador é " + idade + ", sendo parte da categoria Juvenil A");
		} else if (result.equals("D")) {
			System.out.println("A idade do nadador é " + idade + ", sendo parte da categoria Infantil B");
		} else if (result.equals("E")) {
			System.out.println("A idade do nadador é " + idade + ", sendo parte da categoria Infantil A");
		} else if (result.equals("S")) {
			System.out.println("A idade do nadador é " + idade + ", não há nenhuma categoria para essa idade.");
		}
	}
	
	public static String categoria(int idade) {
		if (idade > 17) {
			return "A";

		} else if (idade >= 14) {
			return "B";

		} else if (idade >= 11) {
			return "C";

		} else if (idade >= 8) {
			return "D";

		} else if (idade >= 5) {
			return "E";

		} else {
			return "S";
		}
	}
}
