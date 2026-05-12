package br.com.maxw.produto.controller;

import br.com.maxw.produto.domain.Produto;
import br.com.maxw.produto.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        log.info("POST /api/produtos");
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoService.criar(produto));
    }

    @GetMapping
    public ResponseEntity<List<Produto>> buscarTodos() {
        log.info("GET /api/produtos");
        return ResponseEntity.ok(produtoService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable String id) {
        log.info("GET /api/produtos/{}", id);
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @GetMapping("/sku/{sku}")
    public ResponseEntity<Produto> buscarPorSku(@PathVariable String sku) {
        log.info("GET /api/produtos/sku/{}", sku);
        return ResponseEntity.ok(produtoService.buscarPorSku(sku));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Produto>> buscarPorNome(@RequestParam String nome) {
        log.info("GET /api/produtos/buscar?nome={}", nome);
        return ResponseEntity.ok(produtoService.buscarPorNome(nome));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Produto>> buscarPorCategoria(@PathVariable String categoria) {
        log.info("GET /api/produtos/categoria/{}", categoria);
        return ResponseEntity.ok(produtoService.buscarPorCategoria(categoria));
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Produto>> buscarAtivos() {
        log.info("GET /api/produtos/ativos");
        return ResponseEntity.ok(produtoService.buscarAtivos());
    }

    @GetMapping("/preco")
    public ResponseEntity<List<Produto>> buscarPorFaixaDePreco(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        log.info("GET /api/produtos/preco?min={}&max={}", min, max);
        return ResponseEntity.ok(produtoService.buscarPorFaixaDePreco(min, max));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable String id, @Valid @RequestBody Produto produto) {
        log.info("PUT /api/produtos/{}", id);
        return ResponseEntity.ok(produtoService.atualizar(id, produto));
    }

    @PatchMapping("/{id}/estoque")
    public ResponseEntity<Produto> atualizarEstoque(
            @PathVariable String id,
            @RequestBody Map<String, Integer> body) {
        log.info("PATCH /api/produtos/{}/estoque", id);
        return ResponseEntity.ok(produtoService.atualizarEstoque(id, body.get("quantidade")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        log.info("DELETE /api/produtos/{}", id);
        produtoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
