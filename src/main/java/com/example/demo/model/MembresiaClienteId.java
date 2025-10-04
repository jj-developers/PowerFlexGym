package com.example.demo.model;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class MembresiaClienteId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "id_membresia")
    private Integer idMembresia;
}
