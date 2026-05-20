package While;

import java.util.Scanner;

public class Desafio02 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int opcao;
		int saldo = 0;
		int saque, digito, depositoDepois;

		do {
			System.out.println("Digite a opção desejada: ");
			System.out.println("1 - Consultar saldo");
			System.out.println("2 - Depositar dinheiro");
			System.out.println("3 - Sacar dinheiro");
			System.out.println("4 - Encerrar sistema");
			opcao = ler.nextInt();

			switch (opcao) {
			case 1:
				System.out.println("O seu saldo atual é de " + saldo);
				break;

			case 2:
				System.out.println("Informe a quantia que será depositada: ");
				digito = ler.nextInt();
				depositoDepois = digito + saldo;
				System.out.println("Seu saldo após o depósito é de: " + depositoDepois);
				break;

			case 3:
				System.out.println("Informe a quantia de saque desejado: ");
				saque = ler.nextInt();
				if (saque > saldo) {
					System.out.println("Saldo indisponível");
				} else {
					System.out.println("Saque efetivado");
				}
				break;

			case 4:
				System.out.println("Sistema encerrado!");
				break;

			}
		} while (opcao == 4);
		ler.close();
	}
}