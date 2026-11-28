package br.edu.ifpi.apiprodutos.controller;

import java.net.URI;
import java.util.List;
import br.edu.ifpi.apiprodutos.model.Produto;
import br.edu.ifpi.apiprodutos.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> cadastrar(@Valid @RequestBody Produto produto) {
        Produto salvo = produtoService.cadastrar(produto);
        return ResponseEntity.created(URI.create("/produtos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }

    // DESAFIO: crie os endpoints de consulta por ID, atualização e exclusão.
    // A URI no Location do POST só terá consulta após implementar o desafio 2.

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Produto produto = produtoService.buscarPorId(id);
        return ResponseEntity.ok(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto produtoAtualizado) {
        Produto atualizado = produtoService.atualizar(id, produtoAtualizado);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        produtoService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtro-preco")
    public ResponseEntity<List<Produto>> buscarPorFaixaDePreco(
            @RequestParam Double min,
            @RequestParam Double max) {

        List<Produto> produtos = produtoService.filtrarPorPreco(min, max);
        return ResponseEntity.ok(produtos);
    }
}
