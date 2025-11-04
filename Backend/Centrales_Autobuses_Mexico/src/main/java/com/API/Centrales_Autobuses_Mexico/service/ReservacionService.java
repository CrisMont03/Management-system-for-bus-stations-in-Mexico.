package com.API.Centrales_Autobuses_Mexico.service;

import com.API.Centrales_Autobuses_Mexico.entities.Reservacion;
import com.API.Centrales_Autobuses_Mexico.entities.Ticket;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.ReservacionPK;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.TicketPK;
import com.API.Centrales_Autobuses_Mexico.repository.ReservacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservacionService {

    @Autowired
    private ReservacionRepository reservacionRepository;

    //Mostrar reservaciones
    public List<Reservacion> findAll(){
        return reservacionRepository.findAll();
    }

    //Encontrar reservación
    public Optional<Reservacion> findById(Long id) {
        return reservacionRepository.findById(id);
    }

    //Crear o editar reservación
    public Reservacion save(Reservacion reservacion){
        return reservacionRepository.save(reservacion);
    }

    //Eliminar reservación
    public void deleteById(Long id){
        reservacionRepository.deleteById(id);
    }
}
