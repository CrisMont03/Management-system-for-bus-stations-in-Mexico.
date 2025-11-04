package com.API.Centrales_Autobuses_Mexico.entities.primaryKeys;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class ReservacionPK implements Serializable {

    private Long idBus;
    private Long idBus_Etiqueta;
    private Long idTicket;
    private Long idReservacion;
}
