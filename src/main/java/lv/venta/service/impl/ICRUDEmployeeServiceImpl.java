package lv.venta.service.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lv.venta.model.Department;
import lv.venta.model.Employee;
import lv.venta.repo.IDepartmentRepo;
import lv.venta.repo.IEmployeeRepo;
import lv.venta.service.ICRUDEmployeeService;

@Service
public class ICRUDEmployeeServiceImpl implements ICRUDEmployeeService {

	@Autowired
	IEmployeeRepo employeeRepo;

	@Autowired
	IDepartmentRepo departmentRepo;

	@Override
	public void create(String name, String surname, Department department) throws Exception {
		if (name == null || name.isBlank() || surname == null || surname.isBlank() || department == null) {
			throw new Exception("Employee data is not valid");
		}

		Employee newEmployee = new Employee(name, surname, department);
		employeeRepo.save(newEmployee);

	}

	@Override
	public ArrayList<Employee> retrieveAll() throws Exception {
		ArrayList<Employee> employees = new ArrayList<>(employeeRepo.findAll());
		if (employees.isEmpty()) {
			throw new Exception("No employees found");
		}
		return employees;
	}

	@Override
	public Employee retrieveById(int id) throws Exception {
		if (id < 0 || !employeeRepo.existsById(id)) {
			throw new Exception("Employee with given id does not exist");
		}
		return employeeRepo.findById(id).get();
	}

	@Override
	public void updateById(int id, String name, String surname, Department department) throws Exception {
		if (id < 0 || !employeeRepo.existsById(id)) {
			throw new Exception("Employee with given id does not exist");
		}
		if (name == null || name.isBlank() || surname == null || surname.isBlank() || department == null) {
			throw new Exception("Employee data is not valid");
		}
		Employee employee = employeeRepo.findById(id).get();
		employee.setName(name);
		employee.setSurname(surname);
		employee.setDepartment(department);
		employeeRepo.save(employee);

	}

	@Override
	public void deleteById(int id) throws Exception {
		if (id < 0 || !employeeRepo.existsById(id)) {
			throw new Exception("Employee with given id does not exist");
		}
		Employee employee = employeeRepo.findById(id).get();

		if (employee.getDepartment() != null) {
			Department dept = employee.getDepartment();
			dept.getEmployees().remove(employee);
		}
		employeeRepo.delete(employee);

	}

}
