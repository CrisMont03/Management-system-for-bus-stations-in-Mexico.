package com.API.Centrales_Autobuses_Mexico.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="BUS")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idBus", nullable = false)
    private Long idBus;

    @Column(name = "company", length = 40, nullable = false)
    private String company;

    @Column(name = "weekdays", length = 40)
    private String weekdays;

    @ManyToOne
    @JoinColumn(name = "idCentral", foreignKey = @ForeignKey(name = "FK_BUS_IDCENTRAL"), nullable = false)
    private Central idCentral;
}
