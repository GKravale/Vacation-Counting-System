package lv.venta.repo;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveCalculation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProjectLeaveCalculationRepo extends JpaRepository<ProjectLeaveCalculation, Integer> {
    boolean existsByProjectEmployee(ProjectEmployee projectEmployee);
}
