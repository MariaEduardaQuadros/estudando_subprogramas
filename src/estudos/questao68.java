package estudos;

import java.util.Scanner;

import java.text.DecimalFormat;

public class questao68 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("#0.00");
		
		int contParticipantes = 0;
		int contAbaixoPeso = 0;
		int contPesoSaudavel = 0;
		
		while (true) {
			System.out.println("Deseja informar um valor? [1] Sim [2] Não");
			int op = s.nextInt();
			
			if (op == 1) {
				
				System.out.println("Informe o peso em kg: ");
				double peso = s.nextDouble();
				
				System.out.println("Informe a altura em cm: ");
				double alt = s.nextDouble();
				
				System.out.println("Informe sua idade: ");
				double id = s.nextDouble();
				
				if (peso <= 0 || alt <= 0 || id <= 0) {
					System.out.println("Valor incorreto.: ");
				} else {
					double imc = calculaIMC(peso, alt);
					String classificacao = classificaIMC (peso, id);
					
					System.out.println("IMC: " + df.format(imc));
					contParticipantes++;
					System.out.println("Condição: " + classificacao);
					
					if (classificacao.equals("Peso saudável")) {
						contPesoSaudavel++;
					} else {
						contAbaixoPeso++;
					}
				}
			}
			
			if (op == 2) {
				System.out.println("Programa encerrado.");
				break;
			}
		}
		
		System.out.println("Quantidade de avaliados: " + contParticipantes);
		System.out.println("Quantidade de avaliados com peso saudável: " + contPesoSaudavel);
		System.out.println("Quantidade de avaliados abaixo do peso: " + contAbaixoPeso);
	}
	
	public static double calculaIMC (double peso, double alt) {
		double imc = peso / (alt * alt);
		return imc;
	}
	
	public static String classificaIMC (double peso, double id) {
		if (id >= 18) {
			if (peso >= 60) {
				return "Peso saudável";
			} else {
				return "Abaixo do peso saúdavel.";
			}
		} else if (id >= 13) {
			if (peso >= 45) {
				return "Peso saudável";
			} else {
				return "Abaixo do peso saúdavel.";
			}
		} else {
			if (peso >= 20) {
				return "Peso saudável";
			} else {
				return "Abaixo do peso saúdavel.";
			}
		}
	}
}
