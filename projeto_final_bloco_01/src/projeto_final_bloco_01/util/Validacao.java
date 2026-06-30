package projeto_final_bloco_01.util;

public class Validacao {
	// Valida o preço (não pode ser zero nem negativo)
    public static void validarPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("O preço do produto deve ser maior que R$ 0,00!");
        }
    }

    // Valida o estoque (pode ser 0, mas nunca negativo)
    public static void validarQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa!");
        }
    }

   
   
}
