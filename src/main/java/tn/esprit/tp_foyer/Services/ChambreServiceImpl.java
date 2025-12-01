package tn.esprit.tp_foyer.Services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Etudiant;
import tn.esprit.tp_foyer.Entities.Reservation;
import tn.esprit.tp_foyer.Entities.TypeChambre;
import tn.esprit.tp_foyer.Repositories.ChambreRepository;
import tn.esprit.tp_foyer.Repositories.ReservationRepository;
import tn.esprit.tp_foyer.Repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor

public class ChambreServiceImpl implements IChambreService{

    private final ReservationRepository reservationRepository;
    private final ChambreRepository chambreRepository;
    private final EtudiantRepository etudiantRepository;

    @Override
    public List<Chambre> findAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre findChambrebyid(Long idChambre) {
        return chambreRepository.findById(idChambre).orElse(null);
    }

    @Override
    public Chambre addOrUpdateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public void affecterEtudiantAChambre(Long idEtudiant, Long idChambre) {
        Optional<Chambre> chambreOpt = chambreRepository.findById(idChambre);
        Optional<Etudiant> etudiantOpt = etudiantRepository.findById(idEtudiant);
        if (chambreOpt.isPresent() && etudiantOpt.isPresent()) {
            Etudiant etudiant = etudiantOpt.get();
            Chambre chambre = chambreOpt.get();
            // set association on Etudiant side (assuming Etudiant has a chambre field)
            etudiant.setChambre(chambre);
            etudiantRepository.save(etudiant);
        }
    }

    @Override
    public void desaffecterEtudiantDeChambre(Long idEtudiant, Long idChambre) {
        Optional<Chambre> chambreOpt = chambreRepository.findById(idChambre);
        Optional<Etudiant> etudiantOpt = etudiantRepository.findById(idEtudiant);
        if (chambreOpt.isPresent() && etudiantOpt.isPresent()) {
            Etudiant etudiant = etudiantOpt.get();
            Chambre chambre = chambreOpt.get();
            if (chambre.equals(etudiant.getChambre())) {
                etudiant.setChambre(null);
                etudiantRepository.save(etudiant);
            }
            // also remove any reservation linking this etudiant and chambre
            reservationRepository.findByEtudiantIdAndChambreId(idEtudiant, idChambre)
                    .ifPresent(reservationRepository::delete);
        }
    }

    @Transactional
    public Chambre createChambreAndReservation(Chambre chambre, Reservation reservation) {
        Chambre saved = chambreRepository.save(chambre);
        reservation.setChambre(saved); // Lier la réservation à la chambre
        reservationRepository.save(reservation);
        return saved;
    }

    // --- New query implementations ---
    @Override
    public List<Chambre> findByType(TypeChambre type) {
        return chambreRepository.findByTypeC(type);
    }

    @Override
    public Chambre findByNumero(Long numero) {
        return chambreRepository.findByNumeroChambre(numero).orElse(null);
    }

}
