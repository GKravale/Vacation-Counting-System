package lv.venta.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ProjectLeaveOrder;

public interface IProjectLeaveOrderRepo extends JpaRepository<ProjectLeaveOrder, Integer> {
}
