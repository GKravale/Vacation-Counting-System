package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Employee;

public interface IEmployeeRepo extends JpaRepository<Employee, Integer>{

	ArrayList<Employee> findByDeletedFalse();
	ArrayList<Employee> findByDepartmentDeletedFalse();

}
