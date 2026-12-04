package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.CategorieVehicule;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.VehiculeService;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeDto;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeRequestDto;

import java.math.BigDecimal;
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

    @Operation(summary = "Désaffecter un Véhicule d'une Agence")
    @DeleteMapping("/{idVehicule}/agences/{idAgence}")
    public Vehicule unAssignVehiculeToAgence(@PathVariable Long idVehicule,@PathVariable Long idAgence) {
        return vehiculeService.unAssignVehiculeToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Désaffecter un Équipement d'un Véhicule")
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule unAssignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.unAssignVehiculeToEquipement(idVehicule, idEquipement);
    }


    @PostMapping("{idAgence}")
    public Vehicule addVehiculeAndAssignToAgence(@RequestBody Vehicule vehicule,@PathVariable Long idAgence) {
        return vehiculeService.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @PostMapping("{idAgence}/agences")
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(@RequestBody Vehicule vehicule,@PathVariable Long idAgence) {
        return vehiculeService.addVehiculeWithEquipementAndAssignToAgence(vehicule, idAgence);
    }

    //@GetMapping("/dto/{id}")
    //public VehiculeDto getVehiculeDtoById(@PathVariable Long id) {
        //return vehiculeService.getVehiculeDtoById(id);
    //}
    @Operation(summary = "Lister les vehicules sous forme de DTO")
    @GetMapping("/dto")
    public List<VehiculeDto> getAllVehiculesDto() {
        return vehiculeService.getAllVehicules().stream()
                .map(vehiculeService::toDTO)
                .toList();
    }

    @Operation(summary = "Lire un vehicule sous forme de DTO")
    @GetMapping("/{id}/dto")
    public ResponseEntity<VehiculeDto> getVehiculeDtoById(@PathVariable Long id) {
        VehiculeDto dto = vehiculeService.getVehiculeDtoById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Ajouter un Véhicule (via DTO)")
    @PostMapping("/dto")
    public Vehicule createVehicule(@Valid @RequestBody VehiculeRequestDto vehiculeRequestDto) {
        return vehiculeService.create(vehiculeRequestDto);
    }

    @Operation(summary = "Filtrer par categorie")
    @GetMapping("/categorie/{categorie}")
    List<Vehicule> getVehiculeByCategorie(@PathVariable CategorieVehicule categorie){
        return vehiculeService.getVehiculeByCategorie(categorie);

    }
    @Operation(summary = "Filtrer par categorie and tarif journalier")
    @GetMapping("/categorie/{categorie}/{min}/{max}")
    List<Vehicule> getVehiculeByCategorieAndTarifJournalier(@PathVariable CategorieVehicule categorie,
                                                            @PathVariable  BigDecimal min, @PathVariable BigDecimal max){
        return vehiculeService.getVehiculeByCategorieAndTarifJournalier(categorie,min,max);
    }

    @Operation(summary = "Filtrer par categorie et nom d'agence")
    @GetMapping("/categorie/{categorie}/{nomAgence}")
    List<Vehicule> getVehiculeByCategorieAndAgenceName(
            @PathVariable CategorieVehicule categorie,
            @PathVariable String nomAgence) {

        return vehiculeService.getVehiculeByCategorieAndAgenceName(categorie, nomAgence);
    }

    //@Operation(summary = "Filtrer par categorie et nom d'agence")
    //@GetMapping("/categorie/{categorie}/{nomAgence}")
    //List<Vehicule> getVehiculeByCategorieAndAgenceName(@PathVariable CategorieVehicule categorie, @PathVariable String nomAgence) {
    //  return vehiculeService.getVehiculeByCategorieAndAgenceName(categorie, nomAgence);
    //}

}