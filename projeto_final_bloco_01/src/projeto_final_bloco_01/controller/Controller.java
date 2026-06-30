package projeto_final_bloco_01.controller;

import projeto_final_bloco_01.model.Produto;
import projeto_final_bloco_01.repository.Repository;

import projeto_final_bloco_01.model.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import projeto_final_bloco_01.model.Livro;
import projeto_final_bloco_01.repository.Repository;



public class Controller implements Repository {
	private int id = 0;
	private List<Produto> listaProdutos = new ArrayList<Produto>();
	//private ArrayList<Produto> listaProdutos = new ArrayList<>();
	
	@Override
	public void listarTodosProdutos() {
		// TODO Auto-generated method stub
		if (listaProdutos.isEmpty()) {
            System.out.println("\nNão existem produtos cadastrados!");
            return;
        }
        // Percorre a lista e chama o visualizar de cada produto
        for (var produto : listaProdutos) {
            produto.visualizar();
        }
	}

	@Override
	public void listarProdutoId(int id) {
		Optional<Produto> produto = buscarNaCollection(id);
		if(produto.isPresent())
			produto.get().visualizar();//Pra ver oq tem dentro
		else
			System.out.printf("\n O produto número: %d não foi encontrado!", id);
		
	}
	

	@Override
	public void cadastrarProduto(Produto produto) {
		// TODO Auto-generated method stub
		listaProdutos.add(produto);
		System.out.printf("O produto n° %d foi criado com sucesso!%n", produto.getId());
		
	}

	@Override
	public void atualizarProduto(Produto produto) {
		// TODO Auto-generated method stub
		Optional<Produto> buscaProduto = buscarNaCollection(produto.getId());
	    
	    if(buscaProduto.isPresent()) {
	        listaProdutos.set(listaProdutos.indexOf(buscaProduto.get()), produto);
	        System.out.printf("\nO produto número %d foi atualizado com sucesso!", produto.getId());
	    }
	    else
	        System.out.printf("\nO produto número %d não foi encontrado!", produto.getId());
		
	}
	

	@Override
	public void deletarProduto(int id) {
		// TODO Auto-generated method stub
		Optional<Produto> produto = buscarNaCollection(id);
	    if(produto.isPresent()) {
	        if(listaProdutos.remove(produto.get()))
	            System.out.printf("\nO produto número %d foi excluído com sucesso!", id);
	    } else {
	        System.out.printf("\nO produto número %d não foi encontrado!", id);
	    }
		
	}
	
	public Optional<Produto> buscarNaCollection(int id){
		for(var produto : listaProdutos) {
			if(produto.getId() == id)
				return Optional.of(produto);
			
		}return Optional.empty();
	}
	
	

	// 2. O método ajustado para o e-commerce:
	public int gerarId() {
	    return ++id;
	}

}
