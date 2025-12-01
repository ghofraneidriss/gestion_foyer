package tn.esprit.tp_foyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.Entities.Reservation;
import tn.esprit.tp_foyer.Services.ReservationServiceImpl;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/Reservation")

public class ReservationController {

    final ReservationServiceImpl reservationServiceImpl;

    @PostMapping("/addReservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationServiceImpl.addOrUpdateReservation(reservation);
    }

    @PutMapping("/updateReservation")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationServiceImpl.addOrUpdateReservation(reservation);
    }

    @DeleteMapping("/deleteReservation/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationServiceImpl.deleteReservation(id);
    }
    
    @GetMapping("/getReservation/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return reservationServiceImpl.getReservationById(id);
    }

    @GetMapping("/allReservation")
    public List<Reservation> getAllReservations() {
        return reservationServiceImpl.getAllReservations();
    }

    // Reserve a chambre: pass chambre id and reservation body
    @PostMapping("/reserve/chambre/{chambreId}")
    public Reservation reserveChambre(@PathVariable Long chambreId, @RequestBody Reservation reservation) {
        return reservationServiceImpl.reserveChambre(chambreId, reservation);
    }

    // Cancel a reservation by id
    @PutMapping("/cancel/{reservationId}")
    public Reservation cancelReservation(@PathVariable Long reservationId) {
        return reservationServiceImpl.cancelReservation(reservationId);
    }
}
