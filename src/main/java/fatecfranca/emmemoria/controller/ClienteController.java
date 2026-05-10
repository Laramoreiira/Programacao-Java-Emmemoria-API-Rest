package fatecfranca.emmemoria.controller;

import fatecfranca.emmemoria.model.Cliente;
import fatecfranca.emmemoria.service.ClienteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    // GET - LISTAR TODOS
    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    // POST - CRIAR CLIENTE
    @PostMapping
    public ResponseEntity<Cliente> criar(@RequestBody Cliente cliente) {

        Cliente novoCliente = service.criar(cliente);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(novoCliente);
    }

    // DELETE - REMOVER CLIENTE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {

        boolean removido = service.remover(id);

        if (removido) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // PUT - ATUALIZAR CLIENTE
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(
            @PathVariable Long id,
            @RequestBody Cliente cliente) {

        Cliente atualizado = service.atualizar(id, cliente);

        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        }

        return ResponseEntity.notFound().build();
    }
}