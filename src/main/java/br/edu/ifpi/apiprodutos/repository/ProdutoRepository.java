package br.edu.ifpi.apiprodutos.repository;

import br.edu.ifpi.apiprodutos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // DESAFIO EXTRA: declare uma consulta personalizada após concluir o básico.
}
