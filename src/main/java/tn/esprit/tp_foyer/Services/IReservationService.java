package tn.esprit.tp_foyer.Services;


import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Reservation;

import java.util.List;

public interface IReservationService {
    List<Reservation> getAllReservations();
    Reservation getReservationById(Long id);
    Reservation addOrUpdateReservation(Reservation reservationDto);
    void deleteReservation(Long id);

    // Added contract for reserving and cancelling
    Reservation reserveChambre(Long chambreId, Reservation reservation);
    Reservation cancelReservation(Long reservationId);
    void desaffecterReservationDeChambre(Long idReservation, Long idChambre);
}
