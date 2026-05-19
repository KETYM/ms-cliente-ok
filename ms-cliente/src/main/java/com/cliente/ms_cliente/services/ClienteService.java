package com.cliente.ms_cliente.services;

import com.cliente.ms_cliente.dto.ClienteDTO;
import com.cliente.ms_cliente.exception.RecursoDuplicadoException;
import com.cliente.ms_cliente.model.Cliente;
import com.cliente.ms_cliente.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // 1. LISTAR TODOS (Mapeado a DTO)
    public List<ClienteDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::convertirADto)
                .collect(Collectors.toList());
    }

    // 2. GUARDAR NUEVO CLIENTE (Maneja excepción de duplicado y retorna DTO)
    public ClienteDTO guardar(ClienteDTO dto) {
        if (clienteRepository.findByRutCli(dto.getRutCli()).isPresent()) {
            throw new RecursoDuplicadoException("El cliente con este RUT ya está registrado");
        }

        Cliente cliente = new Cliente();
        cliente.setRutCli(dto.getRutCli());
        cliente.setNombreCli(dto.getNombreCli());
        cliente.setApellidoCli(dto.getApellidoCli());
        cliente.setFechaRegistro(dto.getFechaRegistro());
        cliente.setFechaNacimiento(dto.getFechaNacimiento());
        cliente.setCorreo(dto.getCorreo());
        cliente.setTelefono(dto.getTelefono());

        Cliente guardado = clienteRepository.save(cliente);
        return convertirADto(guardado);
    }

    // 3. BUSCAR POR RUT (Con manejo robusto si no existe)
    public ClienteDTO buscarPorRut(String rut) {
        Cliente cliente = clienteRepository.findByRutCli(rut)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el RUT: " + rut));
        return convertirADto(cliente);
    }

    // 4. ACTUALIZAR CLIENTE EXISTENTE (PUT)
    public ClienteDTO actualizar(Long id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el ID: " + id));

        // Actualizamos los campos (El RUT no lo tocamos por consistencia de negocio)
        cliente.setNombreCli(dto.getNombreCli());
        cliente.setApellidoCli(dto.getApellidoCli());
        cliente.setFechaRegistro(dto.getFechaRegistro());
        cliente.setFechaNacimiento(dto.getFechaNacimiento());
        cliente.setCorreo(dto.getCorreo());
        cliente.setTelefono(dto.getTelefono());

        Cliente actualizado = clienteRepository.save(cliente);
        return convertirADto(actualizado);
    }

    // 5. ELIMINAR CLIENTE (DELETE)
    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el ID: " + id));
        clienteRepository.delete(cliente);
    }

    // 💡 MÉTODO AUXILIAR: Para transformar Entidad a DTO limpiamente
    private ClienteDTO convertirADto(Cliente c) {
        ClienteDTO dto = new ClienteDTO();
        dto.setIdCli(c.getIdCli()); // Asegúrate de que este sea el nombre del ID en tu DTO y Entidad
        dto.setRutCli(c.getRutCli());
        dto.setNombreCli(c.getNombreCli());
        dto.setApellidoCli(c.getApellidoCli());
        dto.setFechaRegistro(c.getFechaRegistro());
        dto.setFechaNacimiento(c.getFechaNacimiento());
        dto.setCorreo(c.getCorreo());
        dto.setTelefono(c.getTelefono());
        return dto;
    }
}