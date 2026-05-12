package br.com.maxw.cliente.controller;

import br.com.maxw.cliente.domain.Cliente;
import br.com.maxw.cliente.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente cliente) {
        log.info("POST /api/clientes");
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.criar(cliente));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> buscarTodos() {
        log.info("GET /api/clientes");
        return ResponseEntity.ok(clienteService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable String id) {
        log.info("GET /api/clientes/{}", id);
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Cliente> buscarPorEmail(@PathVariable String email) {
        log.info("GET /api/clientes/email/{}", email);
        return ResponseEntity.ok(clienteService.buscarPorEmail(email));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cliente>> buscarPorNome(@RequestParam String nome) {
        log.info("GET /api/clientes/buscar?nome={}", nome);
        return ResponseEntity.ok(clienteService.buscarPorNome(nome));
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Cliente>> buscarAtivos() {
        log.info("GET /api/clientes/ativos");
        return ResponseEntity.ok(clienteService.buscarAtivos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable String id, @Valid @RequestBody Cliente cliente) {
        log.info("PUT /api/clientes/{}", id);
        return ResponseEntity.ok(clienteService.atualizar(id, cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        log.info("DELETE /api/clientes/{}", id);
        clienteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
