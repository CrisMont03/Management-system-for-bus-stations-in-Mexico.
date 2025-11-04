package com.API.Centrales_Autobuses_Mexico.repository;

import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Bus_EtiquetaRepository extends JpaRepository<Bus_Etiqueta, Long>{
}
