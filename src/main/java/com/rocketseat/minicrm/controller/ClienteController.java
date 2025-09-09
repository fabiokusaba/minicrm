package com.rocketseat.minicrm.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rocketseat.minicrm.model.Cliente;
import com.rocketseat.minicrm.model.Contato;
import com.rocketseat.minicrm.repository.ClienteRepository;
import com.rocketseat.minicrm.repository.ContatoRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private final ContatoRepository contatoRepository;

    public ClienteController(ClienteRepository clienteRepository, ContatoRepository contatoRepository) {
        this.clienteRepository = clienteRepository;
        this.contatoRepository = contatoRepository;
    }

    @PostMapping
    public ResponseEntity<Cliente> createClient(@RequestBody Cliente payload) {
        Cliente cliente = clienteRepository.save(payload);
        return ResponseEntity.created(URI.create("/clientes/" + cliente.getId())).body(cliente);
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> findAllClients() {
        return ResponseEntity.ok(clienteRepository.findAll());
    }

    @PostMapping("/{clienteId}/contatos")
    public ResponseEntity<Contato> createContact(@PathVariable Long clienteId, @RequestBody Contato payload) {
        var opt = clienteRepository.findById(clienteId);

        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Cliente cliente = opt.get();
        payload.setCliente(cliente);
        Contato contato = contatoRepository.save(payload);

        return ResponseEntity.created(URI.create("/clientes/" + cliente.getId() + "/contatos/" + contato.getId())).body(contato);
    }

    @GetMapping("/{clienteId}/contatos")
    public ResponseEntity<List<Contato>> findContactsByClientId(@PathVariable Long clienteId) {
        return clienteRepository.findById(clienteId)
            .map(cliente -> ResponseEntity.ok(cliente.getContatos()))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
