package tn.esprit.tp_foyer.Services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Reservation;
import tn.esprit.tp_foyer.Repositories.ChambreRepository;
import tn.esprit.tp_foyer.Repositories.ReservationRepository;

import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService{

    private ReservationRepository reservationRepository;
    private ChambreRepository chambreRepository;

    @Transactional
    public Reservation reserveChambre(Long chambreId, Reservation reservation) {
        Chambre chambre = chambreRepository.findById(chambreId)
                .orElseThrow(() -> new EntityNotFoundException("Chambre not found"));
        reservation.setChambre(chambre);
        reservation.setEstValide(Boolean.TRUE);
        return reservationRepository.save(reservation);
    }
    @Transactional
    public Reservation cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new EntityNotFoundException("Reservation not found"));

        Chambre chambre = reservation.getChambre();

        reservation.setChambre(null);
        reservation.setEstValide(Boolean.FALSE);
        Reservation saved = reservationRepository.save(reservation);

        if (chambre != null) {
            try {
                if (chambre.getReservation() != null && chambre.getReservation().getIdReservation() != null
                        && chambre.getReservation().getIdReservation().equals(reservation.getIdReservation())) {
                    chambre.setReservation(null);
                    chambreRepository.save(chambre);
                }
            } catch (Exception ex) {
            }
        }
        return saved;
    }

    @Override
    public void desaffecterReservationDeChambre(Long idReservation, Long idChambre) {

            Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
            Reservation reservation = reservationRepository.findById(idReservation).orElse(null);
            if (chambre != null && reservation != null) {
                Set<Reservation> res = chambre.getReservations();
                if (res != null && res.contains(reservation)) {
                    res.remove(reservation);
                    chambre.setReservations(res);
                    chambreRepository.save(chambre);
                }
            }
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(Long id) {
    return reservationRepository.getReferenceById(id);  }

    @Override
    public Reservation addOrUpdateReservation(Reservation reservationDto) {
        return reservationRepository.save(reservationDto);
    }

    @Override
    public void deleteReservation(Long id){
        reservationRepository.deleteById(id);
    }

}
