package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Client;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.ClientService;

import java.util.List;

@Tag(name="Client", description="Gestion des Clients")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Client")
public class ClientRestController {
    private final ClientService clientService;
    @Operation(summary="Ajouter un Client")
    @PostMapping
    public void createClient(@RequestBody Client client) {
        clientService.createClient(client);
    }
    @Operation(summary="Récupérer un Client par identifiant")
    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.getClientById(id);
    }
    @Operation(summary="Modifier un Client")
    @PutMapping
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }
    @Operation(summary="Supprimer un Client par id")
    @DeleteMapping("{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }
    @Operation(summary="Récupérer la liste complète des Clients")
    @GetMapping
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }
}