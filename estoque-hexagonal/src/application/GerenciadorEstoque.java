package application;

import domain.model.Produto;

import java.util.List;

import domain.model.Estoque;
import domain.ports.input.IGerenciadorEstoque;
import domain.ports.output.IProdutoRepositorio;

public class GerenciadorEstoque implements IGerenciadorEstoque {

    private final IProdutoRepositorio produtoRepo;
    private final Estoque estoque;

    public GerenciadorEstoque(IProdutoRepositorio produtoRepositorio) {
        this.produtoRepo = produtoRepositorio;
        this.estoque = new Estoque();
    }

    @Override
    public Produto consultarProduto(String id) {
        Produto produto = produtoRepo.buscarPorId(id);
        if (produto == null) {
            throw new IllegalArgumentException("Produto com ID '" + id + "' não encontrado.");
        }
        return produto;
    }


    @Override
    public void cadastrarProduto(String nome, String descricao, double preco) {
        String id = String.valueOf(System.currentTimeMillis());
        Produto produto = new Produto(id, nome, preco);
        produtoRepo.salvar(produto);
    }

    @Override
    public void excluirProduto(String id) {
        produtoRepo.buscarPorId(id);
        if (id == null) {
            throw new IllegalArgumentException("Produto com ID '" + id + "' não encontrado.");
        }

        produtoRepo.excluirPorId(id);
    }

    @Override
    public double calcularPrecoMedio() {
        List<Produto> produtos = produtoRepo.listarTodos();
        return estoque.calcularPrecoMedio(produtos);   
    }
    
}
