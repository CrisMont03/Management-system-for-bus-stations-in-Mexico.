package com.API.Centrales_Autobuses_Mexico.service;

import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.Ticket;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.TicketPK;
import com.API.Centrales_Autobuses_Mexico.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    //Mostrar tickets
    public List<Ticket> findAll(){
        return ticketRepository.findAll();
    }

    //Encontrar ticket
    public Optional<Ticket> findById(Long id) {
        return ticketRepository.findById(id);
    }

    //Crear o actualizar ticket
    public Ticket save(Ticket ticket){
        return ticketRepository.save(ticket);
    }

    //Eliminar ticket
    public void deleteById(Long id){
        ticketRepository.deleteById(id);
    }
}
