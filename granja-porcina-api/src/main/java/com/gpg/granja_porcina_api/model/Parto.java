package com.gpg.granja_porcina_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "partos")
public class Parto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parto")
    private Long idParto;

    @ManyToOne
    @JoinColumn(name = "id_cerda", nullable = false)
    @JsonIgnoreProperties({"partoOrigen"})
    private Cerdo cerda;

    @Column(name = "fecha_monta", nullable = false)
    private LocalDate fechaMonta;

    @Column(name = "fecha_parto")
    private LocalDate fechaParto;

    @Column(name = "fecha_destete")
    private LocalDate fechaDestete;

    @Column(name = "cantidad_paridos")
    private Integer cantidadParidos = 0;

    @Column(name = "cantidad_machos")
    private Integer cantidadMachos = 0;

    @Column(name = "cantidad_hembras")
    private Integer cantidadHembras = 0;

    @ManyToOne
    @JoinColumn(name = "id_raza_crias", nullable = false)
    private Raza razaCrias;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_parto", nullable = false)
    private EstadoParto estadoParto = EstadoParto.GESTACION;
}
