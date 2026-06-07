package estudos;

import java.util.Scanner;

public class questao34 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		while (true) {
			System.out.println("Digite o nome de um produto (ou fim para encerrar): ");
			String nome = s.nextLine();
			
			if (nome.equalsIgnoreCase("fim")) {
				System.out.println("Programa encerrado.");
				break;
			}
			
			System.out.println("Digite o valor do produto: ");
			double valor = s.nextDouble();
			
			System.out.println("Digite a quantidade comprada: ");
			int qnt = s.nextInt();
			
			System.out.println("Digite o tipo de pagamento [V] à vista ou [P] parcelado: ");
			String tipo = s.next();

			s.nextLine();
			 
			double valorTotal = calculaTotal(valor, qnt);
			
			System.out.println("O valor total da compra foi de R$" + valorTotal);
			
			double valorFinal = calculaFinal(valorTotal, tipo);
			
			System.out.println("O valor final da compra ficou R$" + valorFinal);
			
			System.out.println("A compra é considerada " + classifica(valorFinal));
			
			System.out.println("O item comprado foi " + nome);
			
		}
	}
	
	public static double calculaTotal (double valor, int qnt) {
		
		double valorTotal = valor * qnt;
		
		return valorTotal;
	}
	
	public static double calculaFinal (double valorTotal, String tipo) {
		if (tipo.equalsIgnoreCase("V")) {
			double valorComDesconto = valorTotal - (valorTotal * 0.10);
			return valorComDesconto;
		} else {
			double valorComAcr = valorTotal + (valorTotal * 0.08);
			return valorComAcr;
		}
	}
	
	public static String classifica (double valorTotal) {
		if (valorTotal > 500) {
			return "cara";
			
		} else if (valorTotal > 100) {
			return "normal";
		} else {
			return "barata";
		}
	}
}
