package lv.venta.service;

import java.util.List;

import lv.venta.model.Employee;

public interface IEmployeeFilterService {

	List<Employee> filterBySurname(String surname);

	List<Employee> filterByDepartment(String departmentTitle);

	List<Employee> filterByProject(String projectTitle);

	List<Employee> filterByScienceBase(String scienceBaseTitle);

    List<Employee> getNonElectedEmployeesToday();

    List<Employee> getElectedEmployeesToday();
}
