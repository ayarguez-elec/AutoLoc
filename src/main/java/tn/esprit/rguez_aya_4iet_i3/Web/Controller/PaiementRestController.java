package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Paiement;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.PaiementService;

import java.util.List;

@Tag(name="Paiement", description="Gestion Paiement")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Paiement")
public class PaiementRestController {

    private final PaiementService paiementService;
    @Operation(summary="Ajouter Paiement")
    @PostMapping
    public void createPaiement(@RequestBody Paiement paiement) {
        paiementService.createPaiement(paiement);
    }
    @Operation(summary="Récupérer Paiement par identifiant")
    @GetMapping("/{id}")
    public Paiement getPaiementById(@PathVariable Long id) {
        return paiementService.getPaiementById(id);
    }
    @Operation(summary="Modifier Paiement")
    @PutMapping
    public Paiement updatePaiement(@RequestBody Paiement paiement) {
        return paiementService.updatePaiement(paiement);
    }
    @Operation(summary="Supprimer Paiement par id")
    @DeleteMapping("{id}")
    public void deletePaiement(@PathVariable Long id) {
        paiementService.deletePaiement(id);
    }
    @Operation(summary="Récupérer la liste complète des paiements")
    @GetMapping
    public List<Paiement> getAllPaiements() {
        return paiementService.getAllPaiements();
    }
}