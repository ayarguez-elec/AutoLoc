package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Contrat;   // ✅ your entity

public interface IContratRepository extends JpaRepository<Contrat, Long> {
}