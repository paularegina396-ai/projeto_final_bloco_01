package projeto_final_bloco_01.repository;

import projeto_final_bloco_01.model.Produto;

public interface Repository {
	// CRUD
		public void listarTodosProdutos();
		public void listarProdutoId(int id);
	   	public void cadastrarProduto(Produto produto);
		public void atualizarProduto(Produto produto);
		public void deletarProduto(int id);

}
