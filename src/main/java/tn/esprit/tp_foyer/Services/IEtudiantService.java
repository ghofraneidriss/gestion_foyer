package tn.esprit.tp_foyer.Services;


import tn.esprit.tp_foyer.Dto.ChambreDto;
import tn.esprit.tp_foyer.Dto.EtudiantDto;

import java.util.List;

public interface IEtudiantService {
    EtudiantDto addOrUpdateEtudiant(EtudiantDto etudiantDto);
    void deleteEtudiant(long id);
    EtudiantDto findEtudiant(long id);
    List<EtudiantDto> findAllEtudiant();
    ChambreDto getChambreByCin(Long cin);
}
