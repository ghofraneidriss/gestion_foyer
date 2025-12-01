package tn.esprit.tp_foyer.Services;


import tn.esprit.tp_foyer.Entities.Foyer;

import java.util.List;

public interface IFoyerService {
    List<Foyer> getAllFoyers();
    Foyer getFoyerById(Long id);
    Foyer addOrUpdateFoyer(Foyer foyerDto);
    void deleteFoyer(Long id);

}
