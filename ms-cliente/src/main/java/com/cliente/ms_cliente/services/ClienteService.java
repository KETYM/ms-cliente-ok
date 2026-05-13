package com.cliente.ms_cliente.services;


import com.cliente.ms_cliente.dto.ClienteDTO;
import com.cliente.ms_cliente.exception.RecursoDuplicadoException;
import com.cliente.ms_cliente.model.Cliente;
import com.cliente.ms_cliente.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente guardar(ClienteDTO dto) {
        // Validamos si ya existe el RUT
        if (clienteRepository.findByRutCli(dto.getRutCli()).isPresent()) {
            throw new RecursoDuplicadoException("El cliente con este RUT ya está registrado");
        }
        Cliente cliente = new Cliente();
        // Pasamos los datos del DTO a la Entidad
        cliente.setRutCli(dto.getRutCli());
        cliente.setNombreCli(dto.getNombreCli());
        cliente.setApellidoCli(dto.getApellidoCli());
        cliente.setFechaRegistro(dto.getFechaRegistro());
        cliente.setFechaNacimiento(dto.getFechaNacimiento());
        cliente.setCorreo(dto.getCorreo());
        cliente.setTelefono(dto.getTelefono());

        return clienteRepository.save(cliente);
    }
    public Cliente buscarPorRut(String rut) {
        return clienteRepository.findByRutCli(rut)
                .orElse(null); // Si no lo encuentra, devuelve null (luego podemos lanzar una Exception)
    }
}