package lv.venta.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lv.venta.model.Employee;
import lv.venta.repo.*;
import lv.venta.service.IEmployeeFilterService;

@Service
public class IEmployeeFilterServiceImpl implements IEmployeeFilterService {

	@Autowired
	private IEmployeeRepo employeeRepo;

	@Override
	public List<Employee> filterBySurname(String surname) {
		return employeeRepo.findBySurnameContainingIgnoreCaseAndDeletedFalse(surname);
	}

	@Override
	public List<Employee> filterByDepartment(String departmentTitle) {
		return employeeRepo.findByDepartment_TitleContainingIgnoreCaseAndDeletedFalse(departmentTitle);
	}

	@Override
	public List<Employee> filterByProject(String projectTitle) {
		return employeeRepo.findByProjectEmployee_Project_TitleContainingIgnoreCaseAndDeletedFalse(projectTitle);
	}

	@Override
	public List<Employee> filterByScienceBase(String positionTitle) {
		return employeeRepo.findByScienceBase_PositionTitleContainingIgnoreCaseAndDeletedFalse(positionTitle);
	}

}
