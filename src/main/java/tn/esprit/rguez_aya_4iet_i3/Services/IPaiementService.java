package tn.esprit.rguez_aya_4iet_i3.Services;

import tn.esprit.rguez_aya_4iet_i3.Domain.Paiement;

import java.util.List;

public interface IPaiementService {

    Paiement createPaiement(Paiement paiement);

    Paiement getPaiementById(Long id);

    Paiement updatePaiement(Paiement paiement);

    void deletePaiement(Long id);

    List<Paiement> getAllPaiements();
}