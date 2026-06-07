package estudos;

import java.util.Scanner;

public class questao38 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		while (true) {
			System.out.println("Informe o nome da cidade (ou fim para encerrar): ");
			String nome = s.next();
			
			if (nome.equalsIgnoreCase("fim")) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			System.out.println("Informe a temperatura registrada: ");
			double temp = s.nextDouble();
			
			System.out.println("Qual escala da temperatura [C] Celsius [F] Fahrenheit: ");
			String escala = s.next();
			
			
			System.out.println("Cidade: " + nome);
			
			double result = converte(temp, escala);
			if (result == -1) {
				System.out.println("Opção inválida de escala.");
			} else {
				System.out.println("Valor convertido: " + result);
			}
			
			System.out.println("Classificação: " + classifica(result));
		}

	}
	
	public static double converte (double temp, String escala) {
		
		if (escala.equalsIgnoreCase("C")) {
			double calcula = (temp * 1.8) + 32;
			return calcula;
		} else if (escala.equalsIgnoreCase("F")) {
			double calcula = (temp - 32) * (5.0 / 9.0);
			return calcula;
		} else {
			return -1;
		}
	}
	
	public static String classifica (double temp) {
		if (temp > 28) {
			return "Quente";
		}  else if (temp >= 15) {
			return "Agradável";
		} else {
			return "Frio";
		}
	}
}
