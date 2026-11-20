package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Agence;
import tn.esprit.rguez_aya_4iet_i3.Domain.Reservation;

public interface IAgenceRepository extends JpaRepository<Agence,Long> {
}
