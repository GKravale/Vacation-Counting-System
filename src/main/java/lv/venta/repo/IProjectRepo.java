package lv.venta.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Project;

public interface IProjectRepo extends JpaRepository<Project, Integer>{

	ArrayList<Project> findByDeletedFalse();

    List<Project> findByProjectEmployees_Employee_IdEmployee(int employeeId);

}
