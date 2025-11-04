package com.API.Centrales_Autobuses_Mexico.controller;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import com.API.Centrales_Autobuses_Mexico.entities.Central;
import com.API.Centrales_Autobuses_Mexico.excepciones.ResourceNotFoundException;
import com.API.Centrales_Autobuses_Mexico.service.BusService;
import com.API.Centrales_Autobuses_Mexico.service.CentralService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/API/Central_Buses_Mex/Bus/")
@CrossOrigin(origins = "http://localhost:4200")
public class BusController {

    @Autowired
    private BusService busService;
    @Autowired
    private CentralService centralService;

    //GET: Sirve para listar todos los buses
    @GetMapping("/metodos")
    public List<Bus> listarTodosLosBuses() {
        return busService.findAll();
    }

    //GET: Sirve para buscar un bus por id
    @GetMapping("/metodos/{id}")
    public ResponseEntity<Bus> encontrarBusById(@PathVariable Long id) {
        Bus bus = busService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus no encontrado con el ID" + id));
        return ResponseEntity.ok(bus);
    }

    // POST: Sirve para guardar un bus
    @PostMapping("/metodos")
    public Bus crearBus(@RequestBody Map<String, Object> busRequest) {
        Long idCentral = Long.valueOf(busRequest.get("idCentral").toString());
        Central central = centralService.findById(idCentral)
                .orElseThrow(() -> new ResourceNotFoundException("Central no encontrada con el ID" + idCentral));

        Bus bus = new Bus();
        bus.setCompany(busRequest.get("company").toString());
        bus.setWeekdays(busRequest.get("weekdays").toString());
        bus.setIdCentral(central);

        return busService.save(bus);
    }

    //PUT: Para actualizar un bus
    @PutMapping("/metodos/{id}")
    public ResponseEntity<Bus> actualizarBus(@PathVariable Long id, @Valid @RequestBody Map<String, Object> busDetalles) {
        Bus bus = busService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus no encontrado con el ID" + id));

        bus.setCompany(busDetalles.get("company").toString());
        bus.setWeekdays(busDetalles.get("weekdays").toString());

        Long idCentral = Long.valueOf(busDetalles.get("idCentral").toString());
        Central central = centralService.findById(idCentral)
                .orElseThrow(() -> new ResourceNotFoundException("Central no encontrada con el ID" + idCentral));
        bus.setIdCentral(central);

        Bus busActualizado = busService.save(bus);
        return ResponseEntity.ok(busActualizado);
    }


    //DELETE: Para eliminar un bus
    @DeleteMapping("/metodos/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarBus(@PathVariable Long id){
        Bus bus = busService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus no encontrado con el ID" + id));

        busService.deleteById(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("eliminado", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}