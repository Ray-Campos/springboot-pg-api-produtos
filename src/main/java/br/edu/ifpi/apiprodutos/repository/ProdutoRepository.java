package br.edu.ifpi.apiprodutos.repository;

import br.edu.ifpi.apiprodutos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // DESAFIO EXTRA: declare uma consulta personalizada após concluir o básico.
    @Query("SELECT p FROM Produto p WHERE p.preco BETWEEN :min AND :max ORDER BY p.preco ASC")
    List<Produto> buscarPorFaixaDePreco(@Param("min") Double precoMin, @Param("max") Double precoMax);
}
