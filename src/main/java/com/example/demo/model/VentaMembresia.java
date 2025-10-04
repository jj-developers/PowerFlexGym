package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ventas_membresias")
public class VentaMembresia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta_membresia", nullable = false)
    private Integer idVentaMembresia;

    @Column(name = "id_cliente", insertable = false, updatable = false)
    private Integer idCliente;

    @Column(name = "id_membresia", nullable = false, insertable = false, updatable = false)
    private Integer idMembresia;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "pago", nullable = false)
    private Double pago;

    @Column(name = "cancelado", nullable = false)
    private Boolean cancelado;

    @Column(name = "id_gimnasio", nullable = false, insertable = false, updatable = false)
    private Integer idGimnasio;

    @Column(name = "id_usuario", nullable = false, insertable = false, updatable = false)
    private Integer idUsuario;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_termino", nullable = false)
    private LocalDate fechaTermino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_membresia", nullable = false)
    private Membresia membresia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_gimnasio", nullable = false)
    private Gimnasio gimnasio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;
}
