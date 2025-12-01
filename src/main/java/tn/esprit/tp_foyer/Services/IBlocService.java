package tn.esprit.tp_foyer.Services;

import tn.esprit.tp_foyer.Dto.BlocDto;
import tn.esprit.tp_foyer.Entities.Bloc;


import java.util.List;

public interface IBlocService  {

    List<BlocDto> findAllBlocs();
    Bloc findBloc(Long idBloc);
    Bloc addOrUpdateBloc(Bloc bloc);
    void deleteBloc(Long idBloc);
    void affecterChambreABloc(Long idChambre, Long idBloc);
    void desaffecterChambreDeBloc(Long idChambre, Long idBloc);

    // New methods for Foyer-Bloc operations
    Bloc createBlocAndFoyer(Bloc bloc, tn.esprit.tp_foyer.Entities.Foyer foyer);
    void affecterBlocAFoyer(Long idBloc, Long idFoyer);
    void desaffecterBlocDeFoyer(Long idBloc);

    // New query methods requested
    List<BlocDto> getBlocsWithoutFoyer();
    List<BlocDto> getBlocsByCapacityGreaterThan(Long minCapacity);
    List<BlocDto> getBlocsByNamePrefix(String prefix);
    List<BlocDto> getBlocsByNamePrefixAndCapacityGreaterThan(String prefix, Long minCapacity);

}
