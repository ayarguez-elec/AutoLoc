package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Contrat;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.ContratService;

import java.util.List;

@Tag(name="Contrat", description="Gestion des Contrats")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Contrat")
public class ContratRestController {
    private final ContratService contratService;
    @Operation(summary="Ajouter un Contrat")
    @PostMapping
    public void createContrat(@RequestBody Contrat contrat) {
        contratService.createContrat(contrat);
    }
    @Operation(summary="Récupérer un Contrat par identifiant")
    @GetMapping("/{id}")
    public Contrat getContratById(@PathVariable Long id) {
        return contratService.getContratById(id);
    }
    @Operation(summary="Modifier un Contrat")
    @PutMapping
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return contratService.updateContrat(contrat);
    }
    @Operation(summary="Supprimer un Contrat par id")
    @DeleteMapping("{id}")
    public void deleteContrat(@PathVariable Long id) {
        contratService.deleteContrat(id);
    }
    @Operation(summary="Récupérer la liste complète des Contrats")
    @GetMapping
    public List<Contrat> getAllContrats() {
        return contratService.getAllContrats();
    }
}