package tn.esprit.tp_foyer.Services;


import tn.esprit.tp_foyer.Entities.Universite;

import java.util.List;

public interface IUniversiteService {
    List<Universite> getAllUniversites();
    Universite getUniversiteById(Long id);
    Universite addOrUpdateUniversite(Universite universite);
    void deleteUniversite(Long id);

}
