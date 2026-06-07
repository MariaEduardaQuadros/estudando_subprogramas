package estudos;

import java.util.Scanner;

public class questao12 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Digite o valor do primeiro lado: ");
		double l1 = s.nextDouble();
		
		System.out.println("Digite o valor do segundo lado: ");
		double l2 = s.nextDouble();
		
		System.out.println("Digite o valor do terceiro lado: ");
		double l3 = s.nextDouble();
		
		int result = verifica(l1, l2, l3);
		if (result == -1) {
			System.out.println("As medidas informadas não formam um triângulo.");
		} else if (result == 1) {
			System.out.println("As medidas formam um Triângulo Equilátero.");
		}  else if (result == 2) {
			System.out.println("As medidas formam um Triângulo Escaleno.");
		} else {
			System.out.println("As medidas formam um Triângulo Isósceles.");
		}
	}
	
	public static int verifica (double l1, double l2, double l3) {
		if (l1 >= (l2 + l3) || l2 >= (l1 + l3) || l3 >= (l2 + l1)) {
			return -1;
		} else if (l1 == l2 && l2 == l3) {
			return 1;
		} else if (l1 != l2 && l2 != l3 && l2 != l1) {
			return 2;
		} else {
			return 3;
		}
	}
}
