package domain.ports.input;

import domain.model.Produto;

public interface IGerenciadorEstoque {
    void cadastrarProduto(String id, String nome, double preco);

    void excluirProduto(String id);

    double calcularPrecoMedio();
    
    Produto consultarProduto(String string);
}