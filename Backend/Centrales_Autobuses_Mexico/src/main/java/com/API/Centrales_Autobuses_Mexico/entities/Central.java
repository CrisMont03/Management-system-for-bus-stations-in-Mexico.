package com.API.Centrales_Autobuses_Mexico.entities;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="CENTRAL")
public class Central {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCentral", nullable = false)
    private Long idCentral;

    @NotBlank(message = "El nombre de la central no puede estar vacío")
    @Column(name = "nameCentral", length = 100, nullable = false)
    private String nameCentral;

    @NotBlank(message = "La ciudad no puede estar vacía")
    @Column(name = "city", length = 100, nullable = false)
    private String city;

    @NotBlank(message = "El nombre del estado no puede estar vacío")
    @Column(name = "stateName", length = 100, nullable = false)
    private String stateName;
}

