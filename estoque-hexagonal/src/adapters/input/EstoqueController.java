package adapters.input;

import adapters.output.ProdutoRepositorioMemoria;
import application.GerenciadorEstoque;
import domain.model.Produto;
import domain.ports.input.IGerenciadorEstoque;
import domain.ports.output.IProdutoRepositorio;

public class EstoqueController {

    public static void main(String[] args) {
            System.out.println("=== SISTEMA DE ESTOQUE - ARQUITETURA HEXAGONAL ===\n");
            
            // Instanciando Driven Adapter (Output)
            IProdutoRepositorio produtoRepositorio = new ProdutoRepositorioMemoria();

            // Injetando adapters no application
            IGerenciadorEstoque gerenciador = new GerenciadorEstoque(produtoRepositorio);

            // Executando Casos de Uso através da Driving Port

            // Caso de Uso: Cadastrar Produtos
            gerenciador.cadastrarProduto("p1", "Teclado Mecânico", 250.00);
            gerenciador.cadastrarProduto("p2", "Mouse Gamer", 180.00);
            gerenciador.cadastrarProduto("p3", "Monitor 24\"", 920.00);

            // Caso de Uso: Consultar Produto
            Produto produto = gerenciador.consultarProduto("p2");
            System.out.println("Produto consultado: " + produto.getNome() + " - R$ " + produto.getPreco());

            // Caso de Uso: Calcular Preço Médio
            double precoMedio = gerenciador.calcularPrecoMedio();
            System.out.println("Preço médio do estoque: R$ " + precoMedio);

            // Caso de Uso: Excluir Produto
            gerenciador.excluirProduto("p1");
            System.out.println("Produto p1 excluído com sucesso.");

    }
    
}
