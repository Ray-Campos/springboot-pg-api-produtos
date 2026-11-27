package br.edu.ifpi.apiprodutos.controller;

import java.net.URI;
import java.util.List;
import br.edu.ifpi.apiprodutos.model.Produto;
import br.edu.ifpi.apiprodutos.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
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
}
