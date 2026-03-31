package adapters.output;

import domain.model.Produto;
import domain.ports.output.IProdutoRepositorio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProdutoRepositorioMemoria implements IProdutoRepositorio {
    private HashMap<String, Produto> armazenamento = new HashMap<>();

    @Override
    public void salvar(Produto produto) {
        armazenamento.put(produto.getId(), produto);
    }

    @Override
    public Produto buscarPorId(String id) {
        return armazenamento.get(id);
    }

    @Override
    public void excluirPorId(String id) {
        armazenamento.remove(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(armazenamento.values());
    }
} 
