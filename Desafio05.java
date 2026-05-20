package While;

import java.util.Scanner;

public class Desafio05 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int carroA = 0;
		int carroB = 0;
		double rodada = 1;

		while (carroA < 100 && carroB < 100) {
			
			System.out.println("Rodada: " + rodada);

			System.out.print("Quantos metros o Carro A percorreu? ");
			carroA = ler.nextInt();

			System.out.print("Quantos metros o Carro B percorreu? ");
			carroB = ler.nextInt();

			if (carroA > carroB) {
				System.out.println("Carro A está liderando!");
			} else if (carroB > carroA) {
				System.out.println("Carro B está liderando!");
			} else {
				System.out.println("Empate");
			}

			System.out.println("Distância atual:");
			System.out.println("Carro A: " + carroA + " metros");
			System.out.println("Carro B: " + carroB + " metros");

			System.out.println();

			rodada++;
		}

		System.out.println("Fim da corrida");

		if (carroA >= 100 && carroB >= 100) {
			System.out.println("A corrida terminou em EMPATE!");
		} else if (carroA >= 100) {
			System.out.println("Carro A venceu a corrida!");
		} else {
			System.out.println("Carro B venceu a corrida!");
		}

		System.out.println("Distância final dos carros:");
		System.out.println("Carro A: " + carroA + " metros");
		System.out.println("Carro B: " + carroB + " metros");

		ler.close();
	}
}