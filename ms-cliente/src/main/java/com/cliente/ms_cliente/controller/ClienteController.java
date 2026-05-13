package com.cliente.ms_cliente.controller;

import com.cliente.ms_cliente.dto.ClienteDTO;
import com.cliente.ms_cliente.model.Cliente;
import com.cliente.ms_cliente.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Cliente> guardar(@Valid @RequestBody ClienteDTO clienteDTO) {
        return ResponseEntity.ok(clienteService.guardar(clienteDTO));
    }

    @GetMapping("/rut/{rut}")
    public ResponseEntity<Cliente> obtenerPorRut(@PathVariable String rut) {
        Cliente cliente = clienteService.buscarPorRut(rut);
        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        } else {
            return ResponseEntity.notFound().build(); // Devuelve 404 si el RUT no existe
            //http://localhost:8082/api/clientes/rut/12.345.678-9 asi se busca.
        }
    }
}