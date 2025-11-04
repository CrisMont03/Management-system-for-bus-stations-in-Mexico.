package com.API.Centrales_Autobuses_Mexico.service;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import com.API.Centrales_Autobuses_Mexico.repository.Bus_EtiquetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Bus_EtiquetaService {

    @Autowired
    private Bus_EtiquetaRepository bus_etiquetaRepository;

    //Mostrar etiquetas de buses
    public List<Bus_Etiqueta> findAll(){
        return bus_etiquetaRepository.findAll();
    }

    //Encontrar etiquetas de buses
    public Optional<Bus_Etiqueta> findById(Long id) {
        return bus_etiquetaRepository.findById(id);
    }

    //Crear o editar etiquetas de buses
    public Bus_Etiqueta save(Bus_Etiqueta bus_etiqueta){
        return bus_etiquetaRepository.save(bus_etiqueta);
    }

    //Eliminar etiquetas de buses
    public void deleteById(Long id){
        bus_etiquetaRepository.deleteById(id);
    }
}
