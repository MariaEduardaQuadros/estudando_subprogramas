package estudos;

import java.util.Scanner;

public class questao45 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o primeiro lado: ");
		double x = s.nextDouble();

		System.out.println("Informe o segundo lado: ");
		double y = s.nextDouble();
		
		System.out.println("Informe o terceiro lado: ");
		double z = s.nextDouble();
		
		System.out.println(tipoTriangulo(x, y, z));
	}
	
	public static String tipoTriangulo(double x, double y, double z) {
		if (x > (y + z) || y > (x + z) || z > (x + y)) {
			return "Não forma um triângulo.";
		} else if (x == y && y == z) {
			return "Triângulo Equilátero";
		} else if ((x != y) && (x != z) && (y != z)) {
			return "Triângulo Escaleno";
		} else {
			return "Triângulo Isósceles";
		}
	}
}
