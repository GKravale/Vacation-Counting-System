package lv.venta.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ProjectEmployee;

public interface IProjectEmployee extends JpaRepository<ProjectEmployee, Integer>{

}
