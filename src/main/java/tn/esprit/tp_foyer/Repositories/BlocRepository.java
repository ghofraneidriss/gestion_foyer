package tn.esprit.tp_foyer.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tp_foyer.Entities.Bloc;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {
    List<Bloc> findByFoyerIsNull();

    List<Bloc> findByCapaciteBlocGreaterThan(Long capacite);

    List<Bloc> findByNomBlocStartingWithIgnoreCase(String prefix);

    List<Bloc> findByNomBlocStartingWithIgnoreCaseAndCapaciteBlocGreaterThan(String prefix, Long capacite);
}
