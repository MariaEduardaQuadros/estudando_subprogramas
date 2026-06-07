package estudos;

import java.util.Scanner;

public class questao35 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		
		while (true) {
			System.out.println("Informe o nome do funcionário (ou sair para encerrar): ");
			String nome = s.next();
			
			if (nome.equalsIgnoreCase("sair")) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			System.out.println("Informe o salário do funcionário: ");
			double salario = s.nextDouble();
			
			System.out.println("Informe a quantidade de horas extras: ");
			double horas = s.nextDouble();
			
			System.out.println("Informe o tipo de contrato [C] Contratado ou [E] Estagiário ");
			String tipo = s.next();
			
			double total = salarioTotal (salario,horas, tipo);
			
			System.out.println("Funcionário: " + nome);
			
			if (total == -1) {
				System.out.println("Opção inválida.");
			} else {
				System.out.println("Salário: R$" + total);
			}
			
			System.out.println("Categoria: " + categoria(total));
		}

	}
	
	public static double salarioTotal (double salario, double horas, String tipo) {
		if (tipo.equalsIgnoreCase("C")) {
			double total = salario + (horas * 25);
			return total;
		} else if (tipo.equalsIgnoreCase("E")) {
			double total = salario + (horas * 15);
			return total;
		} else {
			return -1;
		}
	}
	
	public static String categoria (double salario) {
		if (salario > 5000) {
			return "Sênior";
		} else if (salario >= 2000) {
			return "Pleno";
		} else {
			return "Júnior";
		}
	}
}
