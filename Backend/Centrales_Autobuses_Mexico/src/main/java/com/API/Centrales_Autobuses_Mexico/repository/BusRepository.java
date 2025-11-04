package com.API.Centrales_Autobuses_Mexico.repository;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long>{
}
