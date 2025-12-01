package tn.esprit.tp_foyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.TypeChambre;
import tn.esprit.tp_foyer.Services.ChambreServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/Chambre")
@AllArgsConstructor

public class ChampbreController {


    final ChambreServiceImpl ChambreServiceImpl;

    @PostMapping("/addChambre")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return ChambreServiceImpl.addOrUpdateChambre(chambre);
    }

    @PutMapping("/updateChambre")
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return ChambreServiceImpl.addOrUpdateChambre(chambre);
    }

    @DeleteMapping("/deleteChambre/{id}")
    public void deleteChambre(@PathVariable long id) {
        ChambreServiceImpl.deleteChambre(id);
    }

    @GetMapping("/getChambre/{id}")
    public Chambre getChambre(@PathVariable long id) {
        return ChambreServiceImpl.findChambrebyid(id);
    }

    @GetMapping("/allChambres")
    public List<Chambre> getAllChambres() {
        return ChambreServiceImpl.findAllChambres();
    }

    // --- New endpoints ---
    // List chambres by type: /Chambre/byType?type=DOUBLE
    @GetMapping("/byType")
    public List<Chambre> getChambresByType(@RequestParam("type") TypeChambre type) {
        return ChambreServiceImpl.findByType(type);
    }

    // Get chambre by its numero: /Chambre/byNumero/{numero}
    @GetMapping("/byNumero/{numero}")
    public ResponseEntity<Chambre> getChambreByNumero(@PathVariable Long numero) {
        Chambre c = ChambreServiceImpl.findByNumero(numero);
        return c != null ? ResponseEntity.ok(c) : ResponseEntity.notFound().build();
    }

}
