package br.edu.ifpi.apiprodutos.service;

import java.util.List;
import br.edu.ifpi.apiprodutos.model.Produto;
import br.edu.ifpi.apiprodutos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;

@Service
public class ProdutoService {
    @Autowired
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Produto cadastrar(Produto produto) {
        // O ID é gerado pelo banco. O JSON recebido não pode definir o ID.
        return produtoRepository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<Produto> listar() {
        return produtoRepository.findAll(Sort.by("id"));
    }

    // DESAFIO 2: buscar pelo ID e tratar produto inexistente.
    @Transactional(readOnly = true)
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado com ID: " + id));
    }

    // DESAFIO 3: atualizar um produto existente mantendo seu ID.
    @Transactional
    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com ID: " + id));
        produtoExistente.setNome(produtoAtualizado.getNome());
        produtoExistente.setPreco(produtoAtualizado.getPreco());
        produtoExistente.setQuantidade(produtoAtualizado.getQuantidade());
        return produtoRepository.save(produtoExistente);
    }

    // DESAFIO 4: excluir um produto e tratar produto inexistente.
    @Transactional
    public void excluir(Long id) {
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com ID: " + id));
        produtoRepository.delete(produtoExistente);
    }

    public List<Produto> filtrarPorPreco(Double min, Double max) {
        return produtoRepository.buscarPorFaixaDePreco(min, max);
    }
}
