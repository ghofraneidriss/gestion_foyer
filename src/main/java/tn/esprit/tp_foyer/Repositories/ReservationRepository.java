package tn.esprit.tp_foyer.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tp_foyer.Entities.Reservation;

import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("select r from Reservation r where r.etudiant.id = :etudiantId and r.chambre.idChambre = :chambreId")
    Optional<Reservation> findByEtudiantIdAndChambreId(@Param("etudiantId") Long etudiantId, @Param("chambreId") Long chambreId);
}
