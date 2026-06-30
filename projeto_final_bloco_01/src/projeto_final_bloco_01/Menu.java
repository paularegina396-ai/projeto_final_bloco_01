package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

import projeto_final_bloco_01.controller.Controller;
import projeto_final_bloco_01.model.Livro;
import projeto_final_bloco_01.model.Produto;

public class Menu {

	public static Scanner leia = new Scanner(System.in);
	private static final Controller livroController = new Controller();
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int opcao;
		criarProdutosTeste();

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
					listarProdutos();
					keyPress();
					break;
				case 2:
					System.out.println("Listar Produto pelo ID\n\n");
					procurarProdutoPorId();
					keyPress();
					break;
				case 3:
					System.out.println("Cadastrar Produto\n\n");
					cadastrarProduto();
					keyPress();

					break;
				case 4:
					System.out.println("Atualizar Produto\n\n");
					atualizarProduto();
					keyPress();

					break;
				case 5:
					System.out.println("Deletar produto\n\n");
					deletarProduto();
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
	
	public static void criarProdutosTeste() {
	    // Produto 1: Exemplo de livro de Fantasia
	    livroController.cadastrarProduto(new Livro(
	        livroController.gerarId(), 
	        "O Hobbit", 
	        59.90, 
	        10, 
	        "J.R.R. Tolkien", 
	        "Fantasia"
	    ));

	    // Produto 2: Exemplo de livro de Tecnologia
	    livroController.cadastrarProduto(new Livro(
	        livroController.gerarId(), 
	        "Código Limpo", 
	        89.90, 
	        5, 
	        "Robert C. Martin", 
	        "Tecnologia"
	    ));
	}
	/*public void listarTodosProdutos();
		public void listarProdutoId(int id);
	   	public void cadastrarProduto(Produto produto);
		public void atualizarProduto(Produto produto);
		public void deletarProduto(int id);*/
	
	public static void listarProdutos() {
		livroController.listarTodosProdutos();
	}
	
	public static void cadastrarProduto() {
		System.out.println("Digite o nome do livro: ");
		String nome = leia.nextLine();
		
		System.out.println("Digite o preço do livro: ");
		double preco = leia.nextDouble();
		
		System.out.println("Digite a quantidade em estoque: ");
		int quantidade = leia.nextInt();
		leia.nextLine();
		
		System.out.println("Digite o autor do livro: ");
		String autor = leia.nextLine();
		
		System.out.println("Digite o gênero do livro: ");
		String genero = leia.nextLine();
		
		
		try {
	        // Validações
	        livroController.cadastrarProduto(new Livro(livroController.gerarId(), nome, preco, quantidade, autor, genero));
	    } catch (IllegalArgumentException e) {
	        //  impede o programa de fechar
	        System.out.println("\n*********************************************************");
	        System.out.println("Erro de Validação: " + e.getMessage());
	        System.out.println("*********************************************************");
	    }
	}
	
	public static void procurarProdutoPorId() {
		System.out.println("Digite o ID do produto: ");
		int id = leia.nextInt();
		leia.nextLine(); 
		
		livroController.listarProdutoId(id);
	}
	
	public static void deletarProduto() {
		System.out.println("Digite o ID do produto: ");
		int id = leia.nextInt();
		leia.nextLine(); 
		
		Optional<Produto> produto = livroController.buscarNaCollection(id);
		
		if(produto.isPresent()) {
			System.out.printf("\nTem certeza que você deseja excluir o produto ID %d? (S/N): ", id);
			String confirmacao = leia.nextLine();
			if(confirmacao.equalsIgnoreCase("S"))
				livroController.deletarProduto(id);
			else
				System.out.println("\nA operação de exclusão foi cancelada.");
		} else {
			System.out.printf("\nO produto com o ID %d não foi encontrado.", id);
		}
	}
	
	public static void atualizarProduto() {
		System.out.println("Digite o ID do produto que deseja atualizar: ");
		int id = leia.nextInt();
		leia.nextLine(); 
		
		Optional<Produto> produto = livroController.buscarNaCollection(id);
		
		if(produto.isPresent()) {
			// Obtém os dados atuais
			String nome = produto.get().getNome();
			double preco = produto.get().getPreco();
			int quantidade = produto.get().getQuantidade();
			
			Livro livro = (Livro) produto.get();
			String autor = livro.getAutor();
			String genero = livro.getGenero();
			
			// Atualização opcional de cada atributo
			System.out.printf("Nome atual: %s%nDigite o novo nome (Pressione Enter para manter): ", nome);
			String entrada = leia.nextLine();
			nome = entrada.isEmpty() ? nome : entrada;
			
			System.out.printf("Preço atual: %.2f%nDigite o novo preço (Pressione Enter para manter): ", preco);
			entrada = leia.nextLine();
			preco = entrada.isEmpty() ? preco : Double.parseDouble(entrada.replace(",", "."));
			
			System.out.printf("Estoque atual: %d%nDigite a nova quantidade (Pressione Enter para manter): ", quantidade);
			entrada = leia.nextLine();
			quantidade = entrada.isEmpty() ? quantidade : Integer.parseInt(entrada);
			
			System.out.printf("Autor atual: %s%nDigite o novo autor (Pressione Enter para manter): ", autor);
			entrada = leia.nextLine();
			autor = entrada.isEmpty() ? autor : entrada;
			
			System.out.printf("Gênero atual: %s%nDigite o novo gênero (Pressione Enter para manter): ", genero);
			entrada = leia.nextLine();
			genero = entrada.isEmpty() ? genero : entrada;
			
			// Envia o objeto atualizado para a controller
			try {
			    // Envia o objeto atualizado para a controller
			    livroController.atualizarProduto(new Livro(id, nome, preco, quantidade, autor, genero));
			} catch (IllegalArgumentException e) {
			    System.out.println("\nErro ao atualizar: " + e.getMessage());
			}
			
		} else {
			System.out.printf("\nO produto com o ID %d não foi encontrado!", id);
		}
	}
	
	
}
