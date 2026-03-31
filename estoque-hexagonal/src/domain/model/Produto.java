package domain.model;

public class Produto {

    private String id;
    private String nome;
    private double preco;

    public Produto(String id, String nome, double preco) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID do produto é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto é obrigatório.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço do produto não pode ser negativo.");
        }

        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}