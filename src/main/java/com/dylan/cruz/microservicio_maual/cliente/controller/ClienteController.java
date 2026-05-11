package com.dylan.cruz.microservicio_maual.cliente.controller;

import com.dylan.cruz.microservicio_maual.cliente.dto.ClienteRequestDTO;
import com.dylan.cruz.microservicio_maual.cliente.dto.ClienteResponseDTO;
import com.dylan.cruz.microservicio_maual.cliente.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public List<ClienteResponseDTO> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @GetMapping("/{id}")
    public ClienteResponseDTO getClienteById(@PathVariable UUID id) {
        return clienteService.getClienteById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponseDTO createCliente(@Valid @RequestBody ClienteRequestDTO request) {
        return clienteService.createCliente(request);
    }
}
