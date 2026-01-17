package lv.venta.repo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Employee;

public interface IEmployeeRepo extends JpaRepository<Employee, Integer> {

	ArrayList<Employee> findByDeletedFalse();

	List<Employee> findBySurnameContainingIgnoreCaseAndDeletedFalse(String surname);

	List<Employee> findByDepartment_TitleContainingIgnoreCaseAndDeletedFalse(String title);

	List<Employee> findByProjectEmployee_Project_TitleContainingIgnoreCaseAndDeletedFalse(String projectTitle);

	List<Employee> findByScienceBase_PositionTitleContainingIgnoreCaseAndDeletedFalse(String positionTitle);

    List<Employee> findByIdEmployeeNotInAndDeletedFalse(Collection<Integer> ids);

}
