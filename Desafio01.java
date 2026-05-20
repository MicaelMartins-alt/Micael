package While;

import java.util.Scanner;

public class Desafio01 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int tentativa;
		int senha;

		senha = 1234;
		do {
			System.out.println("Informe a senha do cofre: ");
			tentativa = ler.nextInt();

			switch (tentativa) {
			case 1234:
				System.out.println("Acesso liberado");
				break;
			default:
				System.out.println("Acesso negado! Tente novamente.");
			}
		} while (tentativa != senha);
		tentativa = ler.nextInt();
		ler.close();

	}
}