package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Maintenance;
import tn.esprit.rguez_aya_4iet_i3.Domain.Reservation;

public interface IMaintenanceRepository extends JpaRepository<Maintenance,Long> {
}
