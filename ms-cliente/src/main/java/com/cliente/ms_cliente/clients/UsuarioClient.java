package com.cliente.ms_cliente.clients;

import com.cliente.ms_cliente.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List; // <-- Importación obligatoria para la lista

@FeignClient(name = "ms-usuario", url = "http://localhost:8081/api/usuarios")
public interface UsuarioClient {

    // Al dejar la ruta vacía o en "/", Feign le pegará directo a http://localhost:8081/api/usuarios
    @GetMapping
    List<UsuarioDTO> obtenerUsuarios();
}