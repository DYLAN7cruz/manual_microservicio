package com.dylan.cruz.microservicio_maual.cliente.service;

import com.dylan.cruz.microservicio_maual.cliente.dto.ClienteRequestDTO;
import com.dylan.cruz.microservicio_maual.cliente.dto.ClienteResponseDTO;
import com.dylan.cruz.microservicio_maual.cliente.entity.Cliente;
import com.dylan.cruz.microservicio_maual.cliente.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<ClienteResponseDTO> getAllClientes() {
        return clienteRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ClienteResponseDTO getClienteById(UUID id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id: " + id));
        return mapToDTO(cliente);
    }

    public ClienteResponseDTO createCliente(ClienteRequestDTO request) {
        Cliente cliente = Cliente.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .fechaNacimiento(request.getFechaNacimiento())
                .status(request.getStatus())
                .build();

        Cliente savedCliente = clienteRepository.save(cliente);
        return mapToDTO(savedCliente);
    }

    private ClienteResponseDTO mapToDTO(Cliente cliente) {
        return ClienteResponseDTO.builder()
                .id(cliente.getId())
                .nombres(cliente.getNombres())
                .apellidos(cliente.getApellidos())
                .fechaNacimiento(cliente.getFechaNacimiento())
                .status(cliente.getStatus())
                .build();
    }
}
