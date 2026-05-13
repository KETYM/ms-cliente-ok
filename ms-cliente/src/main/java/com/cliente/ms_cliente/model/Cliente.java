package com.cliente.ms_cliente.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
        import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "clientes")
@Data
@JsonPropertyOrder({ "idCli", "rutCli", "nombreCli", "apellidoCli", "correo", "telefono", "fechaNacimiento", "fechaRegistro" })
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCli;

    @Column(nullable = false, unique = true) // El RUT no puede ser nulo y no se puede repetir
    private String rutCli;

    @Column(nullable = false)
    private String nombreCli;

    @Column(nullable = false)
    private String apellidoCli;

    @Column(nullable = false)
    private LocalDate fechaRegistro;

    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false)
    private String correo;

    @Column(nullable = false)
    private String telefono;
}