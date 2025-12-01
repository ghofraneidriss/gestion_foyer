package tn.esprit.tp_foyer.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tp_foyer.Dto.FoyerDto;
import tn.esprit.tp_foyer.Entities.Foyer;
import tn.esprit.tp_foyer.Repositories.FoyerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor

public class FoyerServiceImpl implements IFoyerService{

    final FoyerRepository FoyerRepository;

    @Override
    public List<Foyer> getAllFoyers() {
        return List.of();
    }

    @Override
    public Foyer getFoyerById(Long id) {
        return FoyerRepository.findById(id).orElse(null);
    }

    @Override
    public Foyer addOrUpdateFoyer(Foyer foyer) {
        return FoyerRepository.save(foyer);
    }

    @Override
    public void deleteFoyer(Long id) {
        FoyerRepository.deleteById(id);

    }
}
