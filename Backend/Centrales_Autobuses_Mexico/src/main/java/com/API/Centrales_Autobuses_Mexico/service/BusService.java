package com.API.Centrales_Autobuses_Mexico.service;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import com.API.Centrales_Autobuses_Mexico.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    //Mostrar buses
    public List<Bus> findAll(){
        return busRepository.findAll();
    }

    //Encontrar buses
    public Optional<Bus> findById(Long id) {
        return busRepository.findById(id);
    }

    //Crear o editar bus
    public Bus save(Bus bus){
        return busRepository.save(bus);
    }

    //Eliminar bus
    public void deleteById(Long id){
        busRepository.deleteById(id);
    }
}