package br.edu.ifpi.apiprodutos.service;

import java.util.List;
import br.edu.ifpi.apiprodutos.model.Produto;
import br.edu.ifpi.apiprodutos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;

@Service
public class ProdutoService {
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
    // DESAFIO 3: atualizar um produto existente mantendo seu ID.
    // DESAFIO 4: excluir um produto e tratar produto inexistente.
}
