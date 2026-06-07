package estudos;

import java.util.Scanner;

public class questao44 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe a idade do nadador: ");
		int idade = s.nextInt();
		
		System.out.println(categoriaNadador(idade));
	}
	
	public static String categoriaNadador(int idade) {
		if (idade > 17) {
			return "Categoria: Adulto";
		} else if (idade >= 14) {
			return "Categoria: Juvenil B";
		} else if (idade >= 11) {
			return "Categoria: Juvenil A";
		} else if (idade >= 8) {
			return "Categoria: Infantil B";
		} else if (idade >= 5) {
			return "Categoria: Infantil A";
		} else {
			return "Sem categoria";
		}
	}
}
