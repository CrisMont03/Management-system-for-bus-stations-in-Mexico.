package com.API.Centrales_Autobuses_Mexico.service;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import com.API.Centrales_Autobuses_Mexico.entities.Central;
import com.API.Centrales_Autobuses_Mexico.repository.CentralRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CentralService {

    @Autowired
    private CentralRepository centralRepository;

    //Mostrar centrales
    public List<Central> findAll(){
        return centralRepository.findAll();
    }

    //Encontrar central
    public Optional<Central> findById(Long id) {
        return centralRepository.findById(id);
    }

    //Crear o editar central
    public Central save(Central central){
        return centralRepository.save(central);
    }

    //Eliminar central
    public void deleteById(Long id){
        centralRepository.deleteById(id);
    }
}