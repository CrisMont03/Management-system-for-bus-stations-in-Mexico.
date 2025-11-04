package com.API.Centrales_Autobuses_Mexico.entities;

import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.ReservacionPK;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="RESERVACION")
public class Reservacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReservacion", nullable = false)
    private Long idReservacion;

    @Column(name = "customerName", length = 50, nullable = false)
    private String customerName;

    @Column(name = "customerPhone", nullable = false)
    private Double customerPhone;

    @Column(name = "email", length = 50, nullable = false)
    private String email;

    @ManyToOne
    @JoinColumn(name = "idTicket", foreignKey = @ForeignKey(name = "FK_RESERVACION_IDTICKET"), nullable = false)
    private Ticket idTicket;
}
