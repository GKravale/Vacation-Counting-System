package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ProjectEmployee;

public interface IProjectEmployeeRepo extends JpaRepository<ProjectEmployee, Integer>{

	ArrayList<ProjectEmployee> findByDeletedFalse();

}
