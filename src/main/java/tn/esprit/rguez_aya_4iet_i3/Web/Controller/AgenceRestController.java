package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Agence;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.AgenceService;

import java.util.List;

@Tag(name="Agence", description="Gestion des Agences")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Agence")
public class AgenceRestController {
    private final AgenceService agenceService;
    @Operation(summary="Ajouter une Agence")
    @PostMapping
    public void createAgence(@RequestBody Agence agence) {
        agenceService.createAgence(agence);
    }
    @Operation(summary="Récupérer une Agence par identifiant")
    @GetMapping("/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }
    @Operation(summary="Modifier une Agence")
    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }
    @Operation(summary="Supprimer une Agence par id")
    @DeleteMapping("{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceService.deleteAgence(id);
    }
    @Operation(summary="Récupérer la liste complète des Agences")
    @GetMapping
    public List<Agence> getAllAgences() {
        return agenceService.getAllAgences();
    }
}