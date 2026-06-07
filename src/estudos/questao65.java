package estudos;

import java.util.Scanner;

public class questao65 {

    public static int contPerfeitos = 0;
    public static int maior1 = 0;
    public static int maior2 = 0;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Deseja calcular? [1] Sim [2] Não");
            int opcao = s.nextInt();

            if (opcao == 2) {
                System.out.println("Programa encerrado.");
                break;
            } else if (opcao == 1) {
                System.out.println("Informe um valor positivo: ");
                int valor = s.nextInt();

                if (valor < 0) {
                    System.out.println("Valor inválido.");
                } else {
                    verificar(valor);
                }
            } else {
                System.out.println("Opção inválida.");
            }
        }

        System.out.println("Quantidade de perfeitos: " + contPerfeitos);
        if (contPerfeitos > 0) {
            System.out.println("Maiores: " + maior1 + " e " + maior2);
        } else {
            System.out.println("Nenhum quadrado perfeito encontrado.");
        }
    }

    public static void verificar(int valor) {
        int raiz = (int) Math.sqrt(valor);

        if (raiz * raiz == valor) {
            contPerfeitos++;
            if (valor > maior1) {
                maior2 = maior1;
                maior1 = valor;
            } else if (valor > maior2) {
                maior2 = valor;
            }
            System.out.println(valor + " é um quadrado perfeito!");
        } else {
            System.out.println(valor + " não é um quadrado perfeito.");
        }
    }
}