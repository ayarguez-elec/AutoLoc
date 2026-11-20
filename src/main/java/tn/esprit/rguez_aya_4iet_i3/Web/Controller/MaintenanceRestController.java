package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Maintenance;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.MaintenanceService;

import java.util.List;

@Tag(name="Maintenance", description="Gestion des Maintenances")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Maintenance")
public class MaintenanceRestController {
    private final MaintenanceService maintenanceService;
    @Operation(summary="Ajouter une Maintenance")
    @PostMapping
    public void createMaintenance(@RequestBody Maintenance maintenance) {
        maintenanceService.createMaintenance(maintenance);
    }
    @Operation(summary="Récupérer une Maintenance par identifiant")
    @GetMapping("/{id}")
    public Maintenance getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }
    @Operation(summary="Modifier une Maintenance")
    @PutMapping
    public Maintenance updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }
    @Operation(summary="Supprimer une Maintenance par id")
    @DeleteMapping("{id}")
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }
    @Operation(summary="Récupérer la liste complète des Maintenances")
    @GetMapping
    public List<Maintenance> getAllMaintenances() {
        return maintenanceService.getAllMaintenances();
    }
}