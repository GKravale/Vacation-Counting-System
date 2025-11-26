package lv.venta.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ProjectLeaveCalculation;

public interface IProjectLeaveCalculationRepo extends JpaRepository<ProjectLeaveCalculation, Integer> {
}
