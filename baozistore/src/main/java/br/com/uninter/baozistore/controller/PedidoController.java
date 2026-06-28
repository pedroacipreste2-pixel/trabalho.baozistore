package br.com.uninter.baozistore.controller;

import br.com.uninter.baozistore.model.Pedido;
import br.com.uninter.baozistore.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @PostMapping // Criar[cite: 1]
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido) {
        return new ResponseEntity<>(repository.save(pedido), HttpStatus.CREATED);
    }

    @GetMapping // Listar todos[cite: 1]
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}") // Consultar por ID[cite: 1]
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") // Apagar[cite: 1]
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}