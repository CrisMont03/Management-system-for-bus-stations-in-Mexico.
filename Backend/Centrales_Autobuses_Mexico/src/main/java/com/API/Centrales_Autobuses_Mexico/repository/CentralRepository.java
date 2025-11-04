package com.API.Centrales_Autobuses_Mexico.repository;

import com.API.Centrales_Autobuses_Mexico.entities.Central;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CentralRepository extends JpaRepository<Central, Long>{
}
