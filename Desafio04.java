package While;

import java.util.Scanner;

public class Desafio04 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int opcao;
		int quantidade = 0;
		double total = 0;

		boolean continuar = true;

		while (continuar) {

			System.out.println("Menu: ");
			System.out.println("1 - Hambúrguer - R$20");
			System.out.println("2 - Refrigerante - R$8");
			System.out.println("3 - Batata Frita - R$15");
			System.out.println("4 - Finalizar pedido");
			System.out.print("Escolha uma opção: ");

			opcao = ler.nextInt();

			switch (opcao) {

			case 1:
				total += 20;
				quantidade++;
				System.out.println("Hambúrguer adicionado!");
				break;

			case 2:
				total += 8;
				quantidade++;
				System.out.println("Refrigerante adicionado!");
				break;

			case 3:
				total += 15;
				quantidade++;
				System.out.println("Batata Frita adicionada!");
				break;

			case 4:
				continuar = false;
				break;

			default:
				System.out.println("Opção inválida!");
			}
		}

		if (total > 100) {
			System.out.println("Você teve 10% de desconto!");
			total = total - (total * 0.10);
		}

		System.out.println("Quantidade de itens: " + quantidade);
		System.out.println("O valor final é de R$" + total);
		ler.close();
	}
}
