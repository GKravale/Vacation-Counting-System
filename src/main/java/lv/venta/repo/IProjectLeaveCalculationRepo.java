package lv.venta.repo;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveCalculation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Optional;

public interface IProjectLeaveCalculationRepo extends JpaRepository<ProjectLeaveCalculation, Integer> {
    boolean existsByProjectEmployee(ProjectEmployee projectEmployee);

    Optional<ProjectLeaveCalculation> findByProjectEmployee_Employee_IdEmployeeAndProjectEmployee_Project_IdProject(int employeeId, int projectId);
    
    ArrayList<ProjectLeaveCalculation> findByDeletedFalse();

    Optional<ProjectLeaveCalculation> findByProjectEmployee(ProjectEmployee projectEmployee);
}
