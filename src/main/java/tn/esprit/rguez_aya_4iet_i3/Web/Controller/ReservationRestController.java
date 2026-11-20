package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Reservation;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.ReservationService;

import java.util.List;

@Tag(name="Reservation", description="Gestion des Réservations")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Reservation")
public class ReservationRestController {
    private final ReservationService reservationService;
    @Operation(summary="Ajouter une Réservation")
    @PostMapping
    public void createReservation(@RequestBody Reservation reservation) {
        reservationService.createReservation(reservation);
    }
    @Operation(summary="Récupérer une Réservation par identifiant")
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }
    @Operation(summary="Modifier une Réservation")
    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }
    @Operation(summary="Supprimer une Réservation par id")
    @DeleteMapping("{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }
    @Operation(summary="Récupérer la liste complète des Réservations")
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }
}