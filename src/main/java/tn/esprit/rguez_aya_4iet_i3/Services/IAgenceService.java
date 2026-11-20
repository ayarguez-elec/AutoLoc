package tn.esprit.rguez_aya_4iet_i3.Services;

import tn.esprit.rguez_aya_4iet_i3.Domain.Agence;

import java.util.List;

public interface IAgenceService {
    Agence createAgence(Agence agence);
    Agence getAgenceById(Long id);
    Agence updateAgence(Agence agence);
    void deleteAgence(Long id);
    List<Agence> getAllAgences();

}
