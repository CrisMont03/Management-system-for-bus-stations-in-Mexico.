package com.API.Centrales_Autobuses_Mexico.repository;

import com.API.Centrales_Autobuses_Mexico.entities.Reservacion;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.ReservacionPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Long>{
}
