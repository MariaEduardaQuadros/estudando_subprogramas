package estudos;

import java.util.Scanner;

public class questao69 {

    public static int contador = 0;
    public static double soma = 0;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int contFuncionarios = 0;
        double maiorSalario = Integer.MIN_VALUE;

        while (true) {
            System.out.println("Deseja informar um salário? [1] Sim [2] Não");
            int op = s.nextInt();

            if (op == 1) {
                System.out.println("Informe o nome do funcionário: ");
                String nome = s.next();

                System.out.println("Informe o salário: ");
                double salario = s.nextDouble();

                if (salario <= 0) {
                    System.out.println("Salário incorreto.");
                } else {
                    soma += salario;
                    contador++;
                    contFuncionarios++;

                    if (salario > maiorSalario) {
                        maiorSalario = salario;
                    }
                }
            } else if (op == 2) {
                System.out.println("Programa encerrado.");
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }

        double media = calculaMedia(soma, contFuncionarios);

        System.out.println("Quantidade de funcionários: " + contFuncionarios);
        System.out.println("Média dos salários: " + media);
        System.out.println("Maior salário: " + maiorSalario);
    }

    public static double calculaMedia(double soma, int contador) {
        if (contador == 0) return 0;
        return soma / contador;
    }
}