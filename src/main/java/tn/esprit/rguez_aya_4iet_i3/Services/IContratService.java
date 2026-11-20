package tn.esprit.rguez_aya_4iet_i3.Services;

import tn.esprit.rguez_aya_4iet_i3.Domain.Contrat;

import java.util.List;

public interface IContratService {

    Contrat createContrat(Contrat contrat);

    Contrat getContratById(Long id);

    Contrat updateContrat(Contrat contrat);

    void deleteContrat(Long id);

    List<Contrat> getAllContrats();
}