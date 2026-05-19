package com.cliente.ms_cliente.controller;

import com.cliente.ms_cliente.dto.ClienteDTO;
import com.cliente.ms_cliente.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // 1. LISTAR TODOS (Retornando lista de DTOs)
    @GetMapping
    public List<ClienteDTO> listar() {
        return clienteService.listarTodos();
    }

    // 2. CREAR CLIENTE (Retornando 201 Created)
    @PostMapping
    public ResponseEntity<ClienteDTO> guardar(@Valid @RequestBody ClienteDTO clienteDTO) {
        ClienteDTO nuevoCliente = clienteService.guardar(clienteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    // 3. BUSCAR POR RUT
    @GetMapping("/rut/{rut}")
    public ResponseEntity<ClienteDTO> obtenerPorRut(@PathVariable String rut) {
        ClienteDTO clienteDTO = clienteService.buscarPorRut(rut);
        return ResponseEntity.ok(clienteDTO);
    }

    // 4. ACTUALIZAR CLIENTE (¡Solo ADMIN en SecurityConfig!)
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteDTO clienteDTO) {
        ClienteDTO actualizado = clienteService.actualizar(id, clienteDTO);
        return ResponseEntity.ok(actualizado);
    }

// ...

    // 5. ELIMINAR CLIENTE
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);

        // Armamos el mapa con el mensaje personalizado
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Cliente eliminado correctamente");

        // Devolvemos un 200 OK con el JSON del mensaje
        return ResponseEntity.ok(respuesta);
    }
    @Autowired
    private com.cliente.ms_cliente.clients.UsuarioClient usuarioClient;

    @GetMapping("/probar-usuarios")
    public ResponseEntity<List<com.cliente.ms_cliente.dto.UsuarioDTO>> probarConexionConUsuarios() {
        // Clientes llama de forma remota a Usuarios a través de Feign
        List<com.cliente.ms_cliente.dto.UsuarioDTO> usuarios = usuarioClient.obtenerUsuarios();
        return ResponseEntity.ok(usuarios);
    }
}