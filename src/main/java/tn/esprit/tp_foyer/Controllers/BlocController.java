package tn.esprit.tp_foyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.Dto.BlocDto;
import tn.esprit.tp_foyer.Entities.Bloc;
import tn.esprit.tp_foyer.Entities.Foyer;
import tn.esprit.tp_foyer.Services.BlocServiceImpl;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocController {
    final BlocServiceImpl blocServiceImpl;

    @PostMapping("/addBloc")
    public BlocDto addBloc(@RequestBody BlocDto blocDTO) {
        // Convert DTO to Entity
        Bloc bloc = convertToEntity(blocDTO);

        // Save to database
        Bloc savedBloc = blocServiceImpl.addOrUpdateBloc(bloc);

        // Convert Entity to DTO for response
        return convertToDto(savedBloc);
    }

    @PutMapping("/updateBloc")
    public ResponseEntity<BlocDto> updateBloc(@RequestBody BlocDto blocDto) {
        Bloc bloc = convertToEntity(blocDto);
        Bloc updatedBloc = blocServiceImpl.addOrUpdateBloc(bloc);
        return ResponseEntity.ok(convertToDto(updatedBloc));
    }

    @DeleteMapping("/deleteBloc/{id}")
    public void deleteBloc(@PathVariable long id) {
        blocServiceImpl.deleteBloc(id);
    }

    // Using the service method that already returns DTO
    @GetMapping("/{bloc-id}")
    public BlocDto findBlocById(@PathVariable("bloc-id") Long idBloc) {
        return blocServiceImpl.getBlocById(idBloc);
    }

    // Using the service method that already returns DTO list
    @GetMapping("/allBloc")
    public List<BlocDto> getBlocs() {
        return blocServiceImpl.getAllBlocs();
    }

    // --- New endpoints for exercise operations ---

    // Create Bloc and Foyer in one call
    @PostMapping("/createWithFoyer")
    public BlocDto createBlocAndFoyer(@RequestBody CreateBlocWithFoyerRequest req) {
        Bloc bloc = convertToEntity(req.bloc);
        Foyer foyer = req.foyer;
        Bloc saved = blocServiceImpl.createBlocAndFoyer(bloc, foyer);
        return convertToDto(saved);
    }

    @PutMapping("/affect/{blocId}/to/foyer/{foyerId}")
    public ResponseEntity<Void> affecterBlocAFoyer(@PathVariable Long blocId, @PathVariable Long foyerId) {
        blocServiceImpl.affecterBlocAFoyer(blocId, foyerId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/desaffect/{blocId}")
    public ResponseEntity<Void> desaffecterBlocDeFoyer(@PathVariable Long blocId) {
        blocServiceImpl.desaffecterBlocDeFoyer(blocId);
        return ResponseEntity.ok().build();
    }

    // 1) Get blocs without assigned foyer
    @GetMapping("/unassigned")
    public List<BlocDto> getUnassignedBlocs() {
        return blocServiceImpl.getBlocsWithoutFoyer();
    }

    // 2) Get blocs with capacity greater than provided value
    @GetMapping("/capacityGreaterThan/{min}")
    public List<BlocDto> getBlocsByCapacity(@PathVariable("min") Long min) {
        return blocServiceImpl.getBlocsByCapacityGreaterThan(min);
    }

    // 3) Get blocs with name starting with prefix
    @GetMapping("/nameStartsWith/{prefix}")
    public List<BlocDto> getBlocsByNamePrefix(@PathVariable("prefix") String prefix) {
        return blocServiceImpl.getBlocsByNamePrefix(prefix);
    }

    // 4) Get blocs with name starting with prefix AND capacity greater than provided value
    @GetMapping("/nameStartsWith/{prefix}/capacityGreaterThan/{min}")
    public List<BlocDto> getBlocsByNamePrefixAndCapacity(@PathVariable String prefix, @PathVariable Long min) {
        return blocServiceImpl.getBlocsByNamePrefixAndCapacityGreaterThan(prefix, min);
    }

    // Helper method to convert DTO to Entity
    private Bloc convertToEntity(BlocDto dto) {
        Bloc bloc = new Bloc();
        bloc.setIdBloc(dto.getIdBloc());
        bloc.setNomBloc(dto.getNomBloc());
        bloc.setCapaciteBloc(dto.getCapaciteBloc());
        return bloc;
    }

    // Helper method to convert Entity to DTO
    private BlocDto convertToDto(Bloc bloc) {
        if (bloc == null) {
            return null;
        }

        BlocDto dto = new BlocDto();
        dto.setIdBloc(bloc.getIdBloc());
        dto.setNomBloc(bloc.getNomBloc());
        dto.setCapaciteBloc(bloc.getCapaciteBloc());

        if (bloc.getFoyer() != null) {
            dto.setFoyerId(bloc.getFoyer().getIdFoyer());
            dto.setFoyerNom(bloc.getFoyer().getNomFoyer());
        }

        return dto;
    }

    // Small DTO-like request class to receive both bloc DTO and Foyer
    public static class CreateBlocWithFoyerRequest {
        public BlocDto bloc;
        public Foyer foyer;
    }
}