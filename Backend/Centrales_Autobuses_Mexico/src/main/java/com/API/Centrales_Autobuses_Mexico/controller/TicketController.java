package com.API.Centrales_Autobuses_Mexico.controller;

import com.API.Centrales_Autobuses_Mexico.entities.Bus;
import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.Ticket;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.Bus_EtiquetaPK;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.TicketPK;
import com.API.Centrales_Autobuses_Mexico.excepciones.ResourceNotFoundException;
import com.API.Centrales_Autobuses_Mexico.service.Bus_EtiquetaService;
import com.API.Centrales_Autobuses_Mexico.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/API/Central_Buses_Mex/Ticket/")
@CrossOrigin(origins = "http://localhost:4200")
public class TicketController {

    @Autowired
    private TicketService ticketService;
    @Autowired
    private Bus_EtiquetaService bus_etiquetaService;

    //GET: Sirve para listar todos los tickets
    @GetMapping("/metodos")
    public List<Ticket> listarTodosLosTickets() {
        return ticketService.findAll();
    }

    //GET: Sirve para buscar un ticket por id
    @GetMapping("/metodos/{id}")
    public ResponseEntity<Ticket> encontrarTicketById(@PathVariable Long id) {
        Ticket ticket = ticketService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con el ID" + id));
        return ResponseEntity.ok(ticket);
    }

    // POST: Sirve para guardar un ticket
    @PostMapping("/metodos")
    public Ticket crearTicket(@RequestBody Map<String, Object> ticketRequest) {
        Long idBus_Etiqueta = Long.valueOf(ticketRequest.get("idBus_Etiqueta").toString());
        Bus_Etiqueta bus_etiqueta = bus_etiquetaService.findById(idBus_Etiqueta)
                .orElseThrow(() -> new ResourceNotFoundException("Bus Etiqueta no encontrado con el ID" + idBus_Etiqueta));

        Ticket ticket = new Ticket();
        ticket.setNumberOfAvailableSeats(Double.valueOf(ticketRequest.get("numberOfAvailableSeats").toString()));
        ticket.setSeat(Double.valueOf(ticketRequest.get("seat").toString()));
        ticket.setDepartureTime(ticketRequest.get("departureTime").toString());
        ticket.setArrivalTime(ticketRequest.get("arrivalTime").toString());
        ticket.setIdBus_Etiqueta(bus_etiqueta);

        return ticketService.save(ticket);
    }

    //PUT: Para actualizar un ticket
    @PutMapping("/metodos/{id}")
    public ResponseEntity<Ticket> actualizarTicket(@PathVariable Long id, @Valid @RequestBody Map<String, Object> ticketDetalles) {
        Ticket ticket = ticketService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con el ID" + id));

        ticket.setNumberOfAvailableSeats(Double.valueOf(ticketDetalles.get("numberOfAvailableSeats").toString()));
        ticket.setSeat(Double.valueOf(ticketDetalles.get("seat").toString()));
        ticket.setDepartureTime(ticketDetalles.get("departureTime").toString());
        ticket.setArrivalTime(ticketDetalles.get("arrivalTime").toString());

        Long idBus_Etiqueta = Long.valueOf(ticketDetalles.get("idBus_Etiqueta").toString());
        Bus_Etiqueta bus_etiqueta = bus_etiquetaService.findById(idBus_Etiqueta)
                .orElseThrow(() -> new ResourceNotFoundException("Bus_Etiqueta no encontrado con el ID" + idBus_Etiqueta));
        ticket.setIdBus_Etiqueta(bus_etiqueta);

        Ticket ticketActualizado = ticketService.save(ticket);
        return ResponseEntity.ok(ticketActualizado);
    }

    // DELETE: Para eliminar un Bus_Etiqueta
    @DeleteMapping("/metodos/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarTicket(@PathVariable Long id){
        Ticket ticket = ticketService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con el ID" + id));

        ticketService.deleteById(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("eliminado", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}
