package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Paiement;
import tn.esprit.rguez_aya_4iet_i3.Domain.Reservation;

public interface IPaiementRepository extends JpaRepository<Paiement,Long> {
}
