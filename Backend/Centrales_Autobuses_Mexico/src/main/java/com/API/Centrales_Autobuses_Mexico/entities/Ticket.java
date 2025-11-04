package com.API.Centrales_Autobuses_Mexico.entities;

import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.TicketPK;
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
@Table(name="TICKET")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idTicket", nullable = false)
    private Long idTicket;

    @Column(name = "numberOfAvailableSeats", nullable = false)
    private Double numberOfAvailableSeats;

    @Column(name = "seat", nullable = false)
    private Double seat;

    @Column(name = "departureTime", nullable = false)
    private String departureTime;

    @Column(name = "arrivalTime", nullable = false)
    private String arrivalTime;

    @ManyToOne
    @JoinColumn(name = "idBus_Etiqueta", foreignKey = @ForeignKey(name = "FK_TICKET_IDBUSETIQUETA"), nullable = false)
    private Bus_Etiqueta idBus_Etiqueta;
}
