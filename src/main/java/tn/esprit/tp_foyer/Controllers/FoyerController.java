package tn.esprit.tp_foyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.Entities.Foyer;
import tn.esprit.tp_foyer.Services.FoyerServiceImpl;

import java.util.List;

@RequestMapping("/Foyer")
@RestController
@AllArgsConstructor

public class FoyerController {
    private final FoyerServiceImpl foyerServiceImpl;

    @PostMapping("/addFoyer")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerServiceImpl.addOrUpdateFoyer(foyer);
    }

    @PutMapping("/updateFoyer")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerServiceImpl.addOrUpdateFoyer(foyer);
    }

    @DeleteMapping("/deleteFoyer/{id}")
    public void deleteFoyer(@PathVariable long id) {
        foyerServiceImpl.deleteFoyer(id);
    }

    @GetMapping("/getFoyer/{id}")
    public Foyer getFoyer(@PathVariable long id) {
        return foyerServiceImpl.getFoyerById(id);
    }

    @GetMapping("/allFoyer")
    public List<Foyer> getAllFoyers() {
        return foyerServiceImpl.getAllFoyers();
    }
}
