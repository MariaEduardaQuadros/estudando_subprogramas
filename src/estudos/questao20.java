package estudos;

import java.text.DecimalFormat;
import java.util.Scanner;

public class questao20 {

	static Scanner s = new Scanner(System.in);

	static DecimalFormat df = new DecimalFormat("####0.00");

	static int quant10 = 0;
	static int quant15 = 0;
	static int quant20 = 0;
	static int quant25 = 0;

	static int quantFora = 0;

	static double somaFora = 0;

	static int contFora = 0;

	public static void main(String[] args) {

		while (true) {

			System.out.println(
					"Informe a largura da caixa (-1 para encerrar):");

			double larg = s.nextDouble();

			if (larg < 0) {
				break;
			}

			System.out.println("Informe a altura da caixa:");
			double alt = s.nextDouble();

			System.out.println("Informe a profundidade da caixa:");
			double prof = s.nextDouble();

			System.out.println(
					"Informe a quantidade de brinquedos deste lote:");

			int quant = s.nextInt();

			processa(larg, prof, alt, quant);
		}

		imprime();

		s.close();
	}

	public static double calculaDiagonal(double l, double p, double a) {

		double somaQuadrados =
				Math.pow(l, 2)
				+ Math.pow(a, 2)
				+ Math.pow(p, 2);

		double md = Math.sqrt(somaQuadrados);

		return md;
	}

	public static void selecionaEsfera(
			double maiorDiagonal,
			int quantBrinquedos) {

		if (maiorDiagonal > 25) {

			quantFora += quantBrinquedos;

			somaFora += maiorDiagonal;

			contFora++;
		}

		else if (maiorDiagonal > 20) {

			quant25 += quantBrinquedos;
		}

		else if (maiorDiagonal > 15) {

			quant20 += quantBrinquedos;
		}

		else if (maiorDiagonal > 10) {

			quant15 += quantBrinquedos;
		}

		else {

			quant10 += quantBrinquedos;
		}
	}

	public static void imprime() {

		System.out.println(
				"\nQuantidade de brinquedos em esferas de 10 cm: "
				+ quant10);

		System.out.println(
				"Quantidade de brinquedos em esferas de 15 cm: "
				+ quant15);

		System.out.println(
				"Quantidade de brinquedos em esferas de 20 cm: "
				+ quant20);

		System.out.println(
				"Quantidade de brinquedos em esferas de 25 cm: "
				+ quant25);

		System.out.println(
				"Quantidade de brinquedos que não podem ser embalados: "
				+ quantFora);

		if (contFora > 0) {

			System.out.println(
					"Tamanho médio das caixas não embaladas: "
					+ df.format(somaFora / contFora));
		}
	}

	public static void processa(
			double larg,
			double prof,
			double alt,
			int quant) {

		double maiorD =
				calculaDiagonal(larg, prof, alt);

		selecionaEsfera(maiorD, quant);
	}
}