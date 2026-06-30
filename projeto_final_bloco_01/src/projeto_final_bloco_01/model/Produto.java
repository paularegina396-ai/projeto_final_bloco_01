package projeto_final_bloco_01.model;

import projeto_final_bloco_01.util.Validacao;

public abstract class Produto {
	private int id;
	private String nome;
	private double preco;
	private int quantidade;
	//Construtor 
	public Produto(int id, String nome, double preco, int quantidade) {
		Validacao.validarPreco(preco);
		Validacao.validarQuantidade(quantidade);
		
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}
	//Getter and setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	//Método visualizar
	public void visualizar() {

		
		
		
		System.out.println("\n\n***********************************************************");
		System.out.println("Dados do produto:");
		System.out.println("***********************************************************");
		System.out.println("Numero do ID: " + this.id);
		System.out.println("Nome do produto: " + this.nome);
		System.out.printf("Preço do produto: R$ %.2f%n", this.preco);
		System.out.println("Quantidade em estoque: " + this.quantidade);
	}
	
	
	

}
