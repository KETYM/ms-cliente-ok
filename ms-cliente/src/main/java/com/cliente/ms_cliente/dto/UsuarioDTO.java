package com.cliente.ms_cliente.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDate;

@Data
@JsonPropertyOrder({ "idUser", "rutUser", "nombreUser", "apellidoUser", "fechaContrato", "salario","rol" })
public class UsuarioDTO {
    private Long idUser;

    @NotBlank(message = "El RUT del usuario es obligatorio")
    private String rutUser;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombreUser;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellidoUser;

    @NotNull(message = "La fecha de contrato es obligatoria")
    private LocalDate fechaContrato;

    @NotNull(message = "El salario no puede estar vacío")
    @Positive(message = "El salario debe ser un monto positivo")
    private Double salario;

    @NotBlank(message="El rol es obligatorio(ADMIN, EMPLEADO,CLIENTE)")
    private String rol;
}