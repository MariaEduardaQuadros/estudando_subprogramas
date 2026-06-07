package estudos;

import java.util.Scanner;

public class questao51 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int senhaCorreta = 54321;
		
		if(tentativas(senhaCorreta)) {
			System.out.println("Acesso aprovado!");
		} else {
			System.out.println("Acesso bloqueado.");
		}
	}
	
	public static boolean tentativas (int senhaCorreta) {
		Scanner s = new Scanner(System.in);
		
		for (int i = 1; i <= 3; i++) {
			System.out.println("Informe a senha: ");
			int senha = s.nextInt();
			
			if (senha == senhaCorreta) {
			    return true;
			} else {
			    System.out.println("Senha incorreta - tentativa " + i + "/3");
			}
		}
		
		return false;
	}
}
