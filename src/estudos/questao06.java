package estudos;

import java.util.Scanner;

public class questao06 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Informe sua idade em anos: ");
		int anos = s.nextInt();
		
		System.out.println("Informe sua idade em meses: ");
		int meses = s.nextInt();
		
		System.out.println("Informe sua idade em dias: ");
		int dias = s.nextInt();
		
		int soma = converte(anos, meses, dias);
		
		System.out.println("A idade em dias é " + soma);
	}
	
	public static int converte(int anos, int meses, int dias) {
		int anosMeses = anos * 365;
		int mesesDias = meses * 30;
		
		int soma = anosMeses + mesesDias + dias;
		
		return soma;
	}
}
