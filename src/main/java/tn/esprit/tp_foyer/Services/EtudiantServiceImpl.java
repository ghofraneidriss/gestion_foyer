package tn.esprit.tp_foyer.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tp_foyer.Dto.ChambreDto;
import tn.esprit.tp_foyer.Dto.EtudiantDto;
import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Etudiant;
import tn.esprit.tp_foyer.Repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {

    private final EtudiantRepository etudiantRepository;

    private Etudiant mapToEntity(EtudiantDto dto) {
        if (dto == null) return null;

        Etudiant etudiant = new Etudiant();
        etudiant.setId(dto.getId());
        etudiant.setNomEt(dto.getNomEt());
        etudiant.setPrenomEt(dto.getPrenomEt());
        etudiant.setCin(dto.getCin());
        etudiant.setEcole(dto.getEcole());
        etudiant.setDateNaissance(dto.getDateNaissance());
        return etudiant;
    }

    private EtudiantDto mapToDto(Etudiant entity) {
        if (entity == null) return null;

        EtudiantDto dto = new EtudiantDto();
        dto.setId(entity.getId());
        dto.setNomEt(entity.getNomEt());
        dto.setPrenomEt(entity.getPrenomEt());
        dto.setCin(entity.getCin());
        dto.setEcole(entity.getEcole());
        dto.setDateNaissance(entity.getDateNaissance());
        return dto;
    }

    @Override
    public EtudiantDto addOrUpdateEtudiant(EtudiantDto etudiantDto) {
        Etudiant etudiant = mapToEntity(etudiantDto);
        Etudiant savedEtudiant = etudiantRepository.save(etudiant);
        return mapToDto(savedEtudiant);
    }

    @Override
    public void deleteEtudiant(long id) {
        etudiantRepository.deleteById(id);
    }

    @Override
    public EtudiantDto findEtudiant(long id) {
        Optional<Etudiant> etudiant = etudiantRepository.findById(id);
        return etudiant.map(this::mapToDto).orElse(null);
    }

    @Override
    public List<EtudiantDto> findAllEtudiant() {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        return etudiants.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ChambreDto getChambreByCin(Long cin) {
        Optional<Chambre> chambreOpt = etudiantRepository.findChambreByCin(cin);
        return chambreOpt.map(this::mapChambreToDto).orElse(null);
    }

    private ChambreDto mapChambreToDto(Chambre c) {
        if (c == null) return null;
        ChambreDto dto = new ChambreDto();
        dto.setIdChambre(c.getIdChambre());
        dto.setNumeroChambre(c.getNumeroChambre());
        dto.setTypeC(c.getTypeC());
        if (c.getBloc() != null) {
            dto.setBlocId(c.getBloc().getIdBloc());
            dto.setBlocNom(c.getBloc().getNomBloc());
        }
        dto.setNombreReservations(c.getReservations() != null ? c.getReservations().size() : 0);
        return dto;
    }
}