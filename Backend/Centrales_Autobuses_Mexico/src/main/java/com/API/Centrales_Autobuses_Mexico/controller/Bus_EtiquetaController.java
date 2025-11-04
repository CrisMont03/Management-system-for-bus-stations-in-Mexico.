package com.API.Centrales_Autobuses_Mexico.controller;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.Central;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import com.API.Centrales_Autobuses_Mexico.excepciones.ResourceNotFoundException;
import com.API.Centrales_Autobuses_Mexico.service.BusService;
import com.API.Centrales_Autobuses_Mexico.service.Bus_EtiquetaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/API/Central_Buses_Mex/Bus_Etiqueta/")
@CrossOrigin(origins = "http://localhost:4200")
public class Bus_EtiquetaController {

    @Autowired
    private Bus_EtiquetaService bus_etiquetaService;
    @Autowired
    private BusService busService;

    //GET: Sirve para listar todos los buses_etiqueta
    @GetMapping("/metodos")
    public List<Bus_Etiqueta> listarTodosLosBusesEtiquetas() {
        return bus_etiquetaService.findAll();
    }

    //GET: Sirve para buscar un bus_etiqueta por id
    @GetMapping("/metodos/{id}")
    public ResponseEntity<Bus_Etiqueta> encontrarBusEtiquetaById(@PathVariable Long id) {
        Bus_Etiqueta bus_etiqueta = bus_etiquetaService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus_Etiqueta no encontrado con el ID" + id));
        return ResponseEntity.ok(bus_etiqueta);
    }

    // POST: Sirve para guardar un Bus_Etiqueta
    @PostMapping("/metodos")
    public Bus_Etiqueta crearBusEtiqueta(@RequestBody Map<String, Object> busEtiquetaRequest) {
        Long idBus = Long.valueOf(busEtiquetaRequest.get("idBus").toString());
        Bus bus = busService.findById(idBus)
                .orElseThrow(() -> new ResourceNotFoundException("Bus no encontrado con el ID" + idBus));

        Bus_Etiqueta bus_etiqueta = new Bus_Etiqueta();
        bus_etiqueta.setDepartureCentralCode(Double.valueOf(busEtiquetaRequest.get("departureCentralCode").toString()));
        bus_etiqueta.setScheduledDepartureTime(busEtiquetaRequest.get("scheduledDepartureTime").toString());
        bus_etiqueta.setArrivalCentralCode(busEtiquetaRequest.get("arrivalCentralCode").toString());
        bus_etiqueta.setScheduledArrivalTime(busEtiquetaRequest.get("scheduledArrivalTime").toString());
        bus_etiqueta.setIdBus(bus);

        return bus_etiquetaService.save(bus_etiqueta);
    }

    //PUT: Para actualizar un bus
    @PutMapping("/metodos/{id}")
    public ResponseEntity<Bus_Etiqueta> actualizarBusEtiqueta(@PathVariable Long id, @Valid @RequestBody Map<String, Object> busEtiquetaDetalles) {
        Bus_Etiqueta bus_etiqueta = bus_etiquetaService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus_Etiqueta no encontrado con el ID" + id));

        bus_etiqueta.setDepartureCentralCode(Double.valueOf(busEtiquetaDetalles.get("departureCentralCode").toString()));
        bus_etiqueta.setScheduledDepartureTime(busEtiquetaDetalles.get("scheduledDepartureTime").toString());
        bus_etiqueta.setArrivalCentralCode(busEtiquetaDetalles.get("arrivalCentralCode").toString());
        bus_etiqueta.setScheduledArrivalTime(busEtiquetaDetalles.get("scheduledArrivalTime").toString());

        Long idBus = Long.valueOf(busEtiquetaDetalles.get("idBus").toString());
        Bus bus = busService.findById(idBus)
                .orElseThrow(() -> new ResourceNotFoundException("Bus no encontrado con el ID" + idBus));
        bus_etiqueta.setIdBus(bus);

        Bus_Etiqueta busEtiquetaActualizado = bus_etiquetaService.save(bus_etiqueta);
        return ResponseEntity.ok(busEtiquetaActualizado);
    }

    // DELETE: Para eliminar un Bus_Etiqueta
    @DeleteMapping("/metodos/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarBus_Etiqueta(@PathVariable Long id){
        Bus_Etiqueta bus_etiqueta = bus_etiquetaService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus_Etiqueta no encontrado con el ID" + id));

        bus_etiquetaService.deleteById(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("eliminado", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}