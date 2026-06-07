package estudos;

import java.util.Scanner;

public class questao17 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o tipo de forma geométrica que deseja: ");
		
		System.out.println("[1] Cubo [2] Paralelepípedo [3] Cilindro [4] Esfera [5] Cones");
		int op = s.nextInt();
		
		if (op == 1) {
			double result = Calcula_Cubo();
			System.out.println("O volume do cubo é " + result);
			
		} else if (op == 2) {
			double result = Calcula_Paralelepipedo();
			System.out.println("O volume do paralelepipedo é " + result);
			
		} else if (op == 3) {
			double result = Calcula_Cilindro();
			System.out.println("O volume do cilindro é " + result);
			
		} else if (op == 4) {
			double result = Calcula_Esfera();
			System.out.println("O volume da esfera é " + result);
			
		}  else if (op == 5) {
			double result = Calcula_Cone();
			System.out.println("O volume do cone é " + result);
			
		} else {
			System.out.println("Opção Inválida");
		}
		
	}	
	
	public static double Calcula_Cubo () {
		Scanner s = new Scanner(System.in);
	
		System.out.println("Informe o valor do lado: ");
		int lado = s.nextInt();
			
		double calcula = Math.pow(lado, 3);
			
		return calcula;
	}
	
	public static double Calcula_Paralelepipedo() {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o valor da largura: ");
		int larg = s.nextInt();
			
		System.out.println("Informe o valor do comprimento: ");
		int comp = s.nextInt();
			
		System.out.println("Informe o valor da altura: ");
		int alt = s.nextInt();
			
		double calcula = larg * comp * alt;
			
		return calcula;
	}
	
	public static double Calcula_Cilindro () {
		Scanner s = new Scanner(System.in);
		System.out.println("Informe o valor do raio: ");
		int raio = s.nextInt();
			
		System.out.println("Informe o valor da altura: ");
		int alt = s.nextInt();
			
		double calcula = Math.PI * Math.pow(raio, 2) * alt;

		return calcula;
	}
	
	public static double Calcula_Esfera () {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o valor do raio: ");
		int raio = s.nextInt();
			
		double calcula = (4/3.0) * Math.PI * Math.pow(raio, 3);

		return calcula;
	}
	
	public static double Calcula_Cone () {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe o valor do raio: ");
		int raio = s.nextInt();
			
		System.out.println("Informe o valor da altura: ");
		int alt = s.nextInt();
			
		double calcula = (1/3.0) * Math.PI * Math.pow(raio, 2) * alt;

		return calcula;
	}
}
