package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Equipement;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.EquipementService;

import java.util.List;

@Tag(name="Equipement", description="Gestion des Équipements")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Equipement")
public class EquipementRestController {
    private final EquipementService equipementService;
    @Operation(summary="Ajouter un Équipement")
    @PostMapping
    public void createEquipement(@RequestBody Equipement equipement) {
        equipementService.createEquipement(equipement);
    }
    @Operation(summary="Récupérer un Équipement par identifiant")
    @GetMapping("/{id}")
    public Equipement getEquipementById(@PathVariable Long id) {
        return equipementService.getEquipementById(id);
    }
    @Operation(summary="Modifier un Équipement")
    @PutMapping
    public Equipement updateEquipement(@RequestBody Equipement equipement) {
        return equipementService.updateEquipement(equipement);
    }
    @Operation(summary="Supprimer un Équipement par id")
    @DeleteMapping("{id}")
    public void deleteEquipement(@PathVariable Long id) {
        equipementService.deleteEquipement(id);
    }
    @Operation(summary="Récupérer la liste complète des Équipements")
    @GetMapping
    public List<Equipement> getAllEquipements() {
        return equipementService.getAllEquipements();
    }
}