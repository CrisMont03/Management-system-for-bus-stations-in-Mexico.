package com.API.Centrales_Autobuses_Mexico.controller;

import com.API.Centrales_Autobuses_Mexico.entities.Central;
import com.API.Centrales_Autobuses_Mexico.service.CentralService;
import com.API.Centrales_Autobuses_Mexico.excepciones.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/API/Central_Buses_Mex/Central/")
@CrossOrigin(origins = "http://localhost:4200")
public class CentralController {

    @Autowired
    private CentralService centralService;

    // GET: Sirve para listar todas las centrales
    @GetMapping("/metodos")
    public List<Central> listarTodasLasCentrales() {
        return centralService.findAll();
    }

    // GET: Sirve para buscar una central por Id
    @GetMapping("/metodos/{id}")
    public ResponseEntity<Central> encontrarCentralById(@PathVariable Long id) {
        Central central = centralService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Central no encontrada con el ID" + id));
        return ResponseEntity.ok(central);
    }

    // POST: Sirve para guardar una central
    @PostMapping("/metodos")
    public Central crearCentral(@Valid @RequestBody Central central) {
        return centralService.save(central);
    }

    // PUT: Para actualizar una central
    @PutMapping("/metodos/{id}")
    public ResponseEntity<Central> actualizarCentral(@PathVariable Long id, @Valid @RequestBody Central detallesCentral) {
        Central central = centralService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Central no encontrada con el ID" + id));

        central.setNameCentral(detallesCentral.getNameCentral());
        central.setCity(detallesCentral.getCity());
        central.setStateName(detallesCentral.getStateName());

        Central centralActualizada = centralService.save(central);
        return ResponseEntity.ok(centralActualizada);
    }

    // DELETE
    @DeleteMapping("/metodos/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarCentral(@PathVariable Long id) {
        Central central = centralService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Central no encontrada con el ID" + id));

        centralService.deleteById(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("eliminado", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}
