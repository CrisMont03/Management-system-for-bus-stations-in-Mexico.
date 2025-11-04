package com.API.Centrales_Autobuses_Mexico.entities;

import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="BUS_ETIQUETA")
public class Bus_Etiqueta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idBus_Etiqueta", nullable = false)
    private Long idBus_Etiqueta;

    @Column(name = "departureCentralCode", nullable = false)
    private Double departureCentralCode;

    @Column(name = "scheduledDepartureTime", nullable = false)
    private String scheduledDepartureTime;

    @Column(name = "arrivalCentralCode", length = 3, nullable = false)
    private String arrivalCentralCode;

    @Column(name = "scheduledArrivalTime", nullable = false)
    private String scheduledArrivalTime;

    @ManyToOne
    @JoinColumn(name = "idBus", foreignKey = @ForeignKey(name = "FK_BUSETIQUETA_IDBUS"), nullable = false)
    private Bus idBus;
}
