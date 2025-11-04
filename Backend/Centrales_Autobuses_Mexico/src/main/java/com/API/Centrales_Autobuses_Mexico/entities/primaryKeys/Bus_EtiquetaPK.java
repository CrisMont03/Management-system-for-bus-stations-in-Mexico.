package com.API.Centrales_Autobuses_Mexico.entities.primaryKeys;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bus_EtiquetaPK implements Serializable {

    private Long idBus;
    private Long idBus_Etiqueta;
}
