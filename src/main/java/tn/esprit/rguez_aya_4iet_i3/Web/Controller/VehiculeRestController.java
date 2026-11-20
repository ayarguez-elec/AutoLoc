package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.VehiculeService;

import java.util.List;

@Tag(name="Vehicule", description="Gestion des Véhicules")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Vehicule")
public class VehiculeRestController {
    private final VehiculeService vehiculeService;
    @Operation(summary="Ajouter un Véhicule")
    @PostMapping
    public void createVehicule(@RequestBody Vehicule vehicule) {
        vehiculeService.createVehicule(vehicule);
    }
    @Operation(summary="Récupérer un Véhicule par identifiant")
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }
    @Operation(summary="Modifier un Véhicule")
    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }
    @Operation(summary="Supprimer un Véhicule par id")
    @DeleteMapping("{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }
    @Operation(summary="Récupérer la liste complète des Véhicules")
    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }
    @PutMapping("{idVehicule}/agences/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule,@PathVariable Long idAgence) {
        return vehiculeService.assignVehiculeToAgence(idVehicule,idAgence);
    }
    @PutMapping("{idVehicule}/{idEquipement}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.assignVehiculeToEquipement(idVehicule,idEquipement);
    }
}