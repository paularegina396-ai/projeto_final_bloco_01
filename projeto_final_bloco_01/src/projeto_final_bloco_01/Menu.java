package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

	public static Scanner leia = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int opcao;

		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                E-Commerce GeekBooks                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Listar todos os Produtos             ");
			System.out.println("            2 - Listar Produto pelo ID              ");
			System.out.println("            3 - Cadastrar Produto              ");
			System.out.println("            4 - Atualizar Produto             ");
			System.out.println("            5 - Deletar produto                     ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro!");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println("\nE-Commerce GeekBooks!");
				sobre();
                 leia.close();
				System.exit(0);
			}

			switch (opcao) {
				case 1:
					System.out.println("Listar todos os Produtos\n\n");
					keyPress();
					break;
				case 2:
					System.out.println("Listar Produto pelo ID\n\n");
					keyPress();
					break;
				case 3:
					System.out.println("Cadastrar Produto\n\n");
					keyPress();

					break;
				case 4:
					System.out.println("Atualizar Produto\n\n");
					keyPress();

					break;
				case 5:
					System.out.println("Deletar produto\n\n");
					keyPress();

					break;
				default:
					System.out.println("\nOpção Inválida!\n");
					keyPress();
					break;
			}
		}
	}
	
	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Paula Leão");
		System.out.println("Generation Brasil - generation@generation.org");
		System.out.println("https://github.com/paularegina396-ai");
		System.out.println("*********************************************************");
	}

	public static void keyPress() {
		System.out.println( "\n\nPressione Enter para Continuar...");
		leia.nextLine();
	}
}
