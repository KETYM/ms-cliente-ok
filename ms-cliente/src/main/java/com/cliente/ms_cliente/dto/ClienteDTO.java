package com.cliente.ms_cliente.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.*;
        import lombok.Data;
import java.time.LocalDate;

@Data
@JsonPropertyOrder({ "idCli", "rutCli", "nombreCli", "apellidoCli", "correo", "telefono", "fechaNacimiento", "fechaRegistro" })
public class ClienteDTO {

    private Long idCli;

    @NotBlank(message = "El RUT del cliente es obligatorio")
    private String rutCli;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombreCli;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellidoCli;

    @NotNull(message = "La fecha de registro es obligatoria")
    private LocalDate fechaRegistro;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    @Email(message = "Debe ingresar un correo válido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;
}
