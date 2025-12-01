package tn.esprit.tp_foyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.Entities.Universite;
import tn.esprit.tp_foyer.Services.IUniversiteService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/universite")

public class UniversiteController {

    private IUniversiteService universiteServiceImpl;

    @PostMapping("/addUniversite")
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteServiceImpl.addOrUpdateUniversite(universite);
    }
    @PutMapping("/updateUniversite")
    public Universite updateUniversite(@RequestBody Universite universite) {
        return universiteServiceImpl.addOrUpdateUniversite(universite);
    }

    @DeleteMapping("/deleteUniversite/{id}")
    public void deleteUniversite(@PathVariable long id) {
        universiteServiceImpl.deleteUniversite(id);
    }

    @GetMapping("/getUniversiteBy/{id}")
    public Universite getUniversite(@PathVariable long id) {
        return universiteServiceImpl.getUniversiteById(id);
    }

    @GetMapping("/allUniversite")
    public List<Universite> getAllUniversites() {
        return universiteServiceImpl.getAllUniversites();
    }
}
