package lv.venta.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Employee;
import lv.venta.model.ProjectEmployee;

public interface IProjectEmployeeRepo extends JpaRepository<ProjectEmployee, Integer>{

	ArrayList<ProjectEmployee> findByDeletedFalse();

    List<ProjectEmployee> findByEmployee_IdEmployee(int idEmployee);

    List<ProjectEmployee> findByEmployee(Employee employee);
}
