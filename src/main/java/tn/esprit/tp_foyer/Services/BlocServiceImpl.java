package tn.esprit.tp_foyer.Services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import tn.esprit.tp_foyer.Dto.BlocDto;
import tn.esprit.tp_foyer.Entities.Bloc;
import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Foyer;
import tn.esprit.tp_foyer.Repositories.BlocRepository;
import tn.esprit.tp_foyer.Repositories.ChambreRepository;
import tn.esprit.tp_foyer.Repositories.FoyerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {

    final BlocRepository blocRepository;
    private FoyerRepository foyerRepository;
    private ChambreRepository chambreRepository;

    // DTO methods implementation
    public BlocDto getBlocById(Long id) {
        Bloc bloc = blocRepository.findById(id).orElse(null);
        if (bloc == null) {
            return null;
        }
        return convertToDto(bloc);
    }

    public List<BlocDto> getAllBlocs() {
        List<Bloc> blocs = blocRepository.findAll();
        return blocs.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Helper method to convert Bloc entity to BlocDto
    private BlocDto convertToDto(Bloc bloc) {
        BlocDto dto = new BlocDto();
        dto.setIdBloc(bloc.getIdBloc());
        dto.setNomBloc(bloc.getNomBloc());
        dto.setCapaciteBloc(bloc.getCapaciteBloc());

        // If you have Foyer information in the DTO
        if (bloc.getFoyer() != null) {
            dto.setFoyerId(bloc.getFoyer().getIdFoyer());
            dto.setFoyerNom(bloc.getFoyer().getNomFoyer());
        }

        return dto;
    }

    @Override
    public List<BlocDto> findAllBlocs() {
        List<Bloc> blocs = blocRepository.findAll();
        return blocs.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());    }

    @Override
    public Bloc findBloc(Long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public Bloc addOrUpdateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void deleteBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public void affecterChambreABloc(Long idChambre, Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        if (bloc != null && chambre != null) {
            chambre.setBloc(bloc);
            chambreRepository.save(chambre);
        }
    }

    @Override
    public void desaffecterChambreDeBloc(Long idChambre, Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        if (bloc != null && chambre != null && bloc.equals(chambre.getBloc())) {
            chambre.setBloc(null);
            chambreRepository.save(chambre);
        }
    }

    // New methods for Foyer-Bloc operations
    @Transactional
    @Override
    public Bloc createBlocAndFoyer(Bloc bloc, Foyer foyer) {
        Foyer savedFoyer = foyerRepository.save(foyer);
        bloc.setFoyer(savedFoyer);
        return blocRepository.save(bloc);
    }

    @Override
    public void affecterBlocAFoyer(Long idBloc, Long idFoyer) {
        Bloc bloc = blocRepository.findById(idBloc).orElseThrow(() -> new EntityNotFoundException("Bloc not found"));
        Foyer foyer = foyerRepository.findById(idFoyer).orElseThrow(() -> new EntityNotFoundException("Foyer not found"));
        bloc.setFoyer(foyer);
        blocRepository.save(bloc);
    }

    @Override
    public void desaffecterBlocDeFoyer(Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        if (bloc != null && bloc.getFoyer() != null) {
            bloc.setFoyer(null);
            blocRepository.save(bloc);
        }
    }

    // --- New query methods ---
    @Override
    public List<BlocDto> getBlocsWithoutFoyer() {
        return blocRepository.findByFoyerIsNull()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BlocDto> getBlocsByCapacityGreaterThan(Long minCapacity) {
        return blocRepository.findByCapaciteBlocGreaterThan(minCapacity)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BlocDto> getBlocsByNamePrefix(String prefix) {
        return blocRepository.findByNomBlocStartingWithIgnoreCase(prefix)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BlocDto> getBlocsByNamePrefixAndCapacityGreaterThan(String prefix, Long minCapacity) {
        return blocRepository.findByNomBlocStartingWithIgnoreCaseAndCapaciteBlocGreaterThan(prefix, minCapacity)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }


}