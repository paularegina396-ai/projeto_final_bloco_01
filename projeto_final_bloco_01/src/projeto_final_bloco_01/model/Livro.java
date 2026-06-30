package projeto_final_bloco_01.model;

public class Livro extends Produto {
	//Atributos
	private String autor;
	private String genero;
	//Construtor
	public Livro(int id, String nome, double preco, int quantidade, String autor, String genero) {
		super(id, nome, preco, quantidade);
		// TODO Auto-generated constructor stub
		this.autor = autor;
		this.genero = genero;
	}
	//Getter and setters
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	//Método visualizar sobreescrito
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("Autor do Livro: %s%n", this.autor);
		System.out.printf("Gênero do Livro: %s%n", this.genero);
	}
	
	
}
