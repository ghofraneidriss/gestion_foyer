package tn.esprit.tp_foyer.Services;


import tn.esprit.tp_foyer.Dto.ChambreDto;
import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Reservation;
import tn.esprit.tp_foyer.Entities.TypeChambre;

import java.util.List;

public interface IChambreService {
    List<Chambre> findAllChambres();
    Chambre findChambrebyid(Long idChambre);
    Chambre addOrUpdateChambre(Chambre chambre);
    void deleteChambre(Long idChambre);
    void affecterEtudiantAChambre(Long idEtudiant, Long idChambre);
    void desaffecterEtudiantDeChambre(Long idEtudiant, Long idChambre);
    Chambre createChambreAndReservation(Chambre chambre, Reservation reservation);

    // New query methods
    List<Chambre> findByType(TypeChambre type);
    Chambre findByNumero(Long numero);
}
