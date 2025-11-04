package com.API.Centrales_Autobuses_Mexico.repository;

import com.API.Centrales_Autobuses_Mexico.entities.Ticket;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.TicketPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long>{
}
