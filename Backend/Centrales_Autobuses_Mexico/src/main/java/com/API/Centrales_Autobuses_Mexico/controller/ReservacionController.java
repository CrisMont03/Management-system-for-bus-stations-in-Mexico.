package com.API.Centrales_Autobuses_Mexico.controller;

import com.API.Centrales_Autobuses_Mexico.entities.Bus_Etiqueta;
import com.API.Centrales_Autobuses_Mexico.entities.Reservacion;
import com.API.Centrales_Autobuses_Mexico.entities.Ticket;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.ReservacionPK;
import com.API.Centrales_Autobuses_Mexico.entities.primaryKeys.TicketPK;
import com.API.Centrales_Autobuses_Mexico.excepciones.ResourceNotFoundException;
import com.API.Centrales_Autobuses_Mexico.service.ReservacionService;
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
@RequestMapping("/API/Central_Buses_Mex/Reservacion/")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservacionController {

    @Autowired
    private ReservacionService reservacionService;
    @Autowired
    private TicketService ticketService;

    //GET: Sirve para listar todas las reservaciones
    @GetMapping("/metodos")
    public List<Reservacion> listarTodasLasReservaciones() {
        return reservacionService.findAll();
    }

    //GET: Sirve para buscar una reservación por id
    @GetMapping("/metodos/{id}")
    public ResponseEntity<Reservacion> encontrarReservacionById(@PathVariable Long id) {
        Reservacion reservacion = reservacionService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservación no encontrada con el ID" + id));
        return ResponseEntity.ok(reservacion);
    }

    // POST: Sirve para guardar una reservación
    @PostMapping("/metodos")
    public Reservacion crearReservacion(@RequestBody Map<String, Object> reservacionRequest) {
        Long idTicket = Long.valueOf(reservacionRequest.get("idTicket").toString());
        Ticket ticket = ticketService.findById(idTicket)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con el ID" + idTicket));

        Reservacion reservacion = new Reservacion();
        reservacion.setCustomerName(reservacionRequest.get("customerName").toString());
        reservacion.setCustomerPhone(Double.valueOf(reservacionRequest.get("customerPhone").toString()));
        reservacion.setEmail(reservacionRequest.get("email").toString());
        reservacion.setIdTicket(ticket);

        return reservacionService.save(reservacion);
    }

    //PUT: Para actualizar una reservación
    @PutMapping("/metodos/{id}")
    public ResponseEntity<Reservacion> actualizarReservacion(@PathVariable Long id, @Valid @RequestBody Map<String, Object> reservacionDetalles) {
        Reservacion reservacion = reservacionService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservación no encontrada con el ID" + id));

        reservacion.setCustomerName(reservacionDetalles.get("customerName").toString());
        reservacion.setCustomerPhone(Double.valueOf(reservacionDetalles.get("customerPhone").toString()));
        reservacion.setEmail(reservacionDetalles.get("email").toString());

        Long idTicket = Long.valueOf(reservacionDetalles.get("idTicket").toString());
        Ticket ticket = ticketService.findById(idTicket)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con el ID" + idTicket));
        reservacion.setIdTicket(ticket);

        Reservacion reservacionActualizado = reservacionService.save(reservacion);
        return ResponseEntity.ok(reservacionActualizado);
    }

    // DELETE: Para eliminar una reservación
    @DeleteMapping("/metodos/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarReservacion(@PathVariable Long id){
        Reservacion reservacion = reservacionService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservación no encontrada con el ID" + id));

        reservacionService.deleteById(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("eliminado", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}