package estudos;

import java.util.Scanner;

public class questao27 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o primeiro valor: ");
		int a = s.nextInt();
		
		System.out.println("Informe o segundo valor: ");
		int b = s.nextInt();
		
		System.out.println("Informe o terceiro valor: ");
		int c = s.nextInt();
		
		String result = triangulo (a,b,c);
		
		if (result.equals("f")) {
			System.out.println("Não foi possível formar um triângulo");
		} else if (result.equals("eq")) {
			System.out.println("As medidas formam um triângulo equilátero.");
		} else if (result.equals("es")) {
			System.out.println("As medidas formam um triângulo escaleno.");
		} else {
			System.out.println("As medidas formam um triângulo isósceles.");
		}
	}
	
	public static String triangulo(double a, double b, double c) {
		
		if (a >= b + c || b >= a + c || c >= a + b) {
			return "f";
		} else if (a == b && b == c){
			return "eq";
		} else if (a != b && b != c && a != c) {
			return "es";
		} else {
			return "i";
		}
	}
}
