package tn.esprit.tp_foyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.Dto.ChambreDto;
import tn.esprit.tp_foyer.Dto.EtudiantDto;
import tn.esprit.tp_foyer.Services.EtudiantServiceImpl;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Etudiant")
public class EtudiantController {
    private final EtudiantServiceImpl etudiantServiceImpl;


    @PostMapping("/addEtudiant")
    public EtudiantDto addEtudiant(@RequestBody EtudiantDto etudiantDto) {
        return etudiantServiceImpl.addOrUpdateEtudiant(etudiantDto);
    }

    @PutMapping("/updateEtudiant")
    public EtudiantDto updateEtudiant(@RequestBody EtudiantDto etudiantDto) {
        return etudiantServiceImpl.addOrUpdateEtudiant(etudiantDto);
    }

    @DeleteMapping("/deleteEtudiant/{id}")
    public void deleteEtudiant(@PathVariable long id) {
        etudiantServiceImpl.deleteEtudiant(id);
    }

    @GetMapping("/getEtudiant/{id}")
    public EtudiantDto getEtudiant(@PathVariable long id) {
        return etudiantServiceImpl.findEtudiant(id);
    }

    @GetMapping("/allEtudiant")
    public List<EtudiantDto> getAllEtudiants() {
        return etudiantServiceImpl.findAllEtudiant();
    }

    @GetMapping("/getChambreByCin/{cin}")
    public ChambreDto getChambreByCin(@PathVariable Long cin) {
        return etudiantServiceImpl.getChambreByCin(cin);
    }
}
