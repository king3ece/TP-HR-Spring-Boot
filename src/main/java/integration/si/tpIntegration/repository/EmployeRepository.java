package integration.si.tpIntegration.repository;

import integration.si.tpIntegration.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<Employe, Long> {
}
