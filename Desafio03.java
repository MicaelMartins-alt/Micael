package While;

import java.util.Scanner;

public class Desafio03 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int vida = 100;
		int dano;

		System.out.println("Sobrevivência do guerreiro");

		while (vida > 0) {

			System.out.print("Informe o dano recebido: ");
			dano = ler.nextInt();

			vida = vida - dano;

			if (vida < 0) {
				vida = 0;
			}

			System.out.println("Vida restante: " + vida);
		}

		System.out.println("GAME OVER");
		ler.close();
	}
}