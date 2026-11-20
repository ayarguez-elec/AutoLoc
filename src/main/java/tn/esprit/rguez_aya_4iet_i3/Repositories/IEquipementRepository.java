package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Equipement;
import tn.esprit.rguez_aya_4iet_i3.Domain.Reservation;

public interface IEquipementRepository extends JpaRepository<Equipement,Long> {
}
