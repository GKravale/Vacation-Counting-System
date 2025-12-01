package lv.venta.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.Employee;
import lv.venta.model.Project;
import lv.venta.model.ProjectEmployee;
import lv.venta.repo.IEmployeeRepo;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.repo.IProjectRepo;
import lv.venta.service.ICRUDProjectEmployeeService;

@Service
public class ICRUDProjectEmployeeServiceImpl implements ICRUDProjectEmployeeService {

	@Autowired
	private IProjectEmployeeRepo projectEmployeeRepo;

	@Autowired
	private IEmployeeRepo employeeRepo;

	@Autowired
	private IProjectRepo projectRepo;

	@Override
	public void create(Employee employee, Project project, String position, LocalDate startDate, LocalDate endDate)
			throws Exception {

		if (employee == null || project == null || position == null || position.isBlank() || startDate == null
				|| endDate == null || endDate.isBefore(startDate)) {
			throw new Exception("ProjectEmployee data is not valid");
		}

		// Load persistent entities
		Employee realEmployee = employeeRepo.findById(employee.getIdEmployee())
				.orElseThrow(() -> new Exception("Employee not found"));

		Project realProject = projectRepo.findById(project.getIdProject())
				.orElseThrow(() -> new Exception("Project not found"));

		ProjectEmployee newPE = new ProjectEmployee();
		newPE.setEmployee(realEmployee);
		newPE.setProject(realProject);
		newPE.setPosition(position);
		newPE.setStartDate(startDate);
		newPE.setEndDate(endDate);

		projectEmployeeRepo.save(newPE);
	}

	@Override
	public ArrayList<ProjectEmployee> retrieveAll() throws Exception {
		ArrayList<ProjectEmployee> all = new ArrayList<>(projectEmployeeRepo.findAll());
		if (all.isEmpty()) {
			throw new Exception("No ProjectEmployee entries found");
		}
		return all;
	}

	@Override
	public ProjectEmployee retrieveById(int id) throws Exception {
		if (id < 0 || !projectEmployeeRepo.existsById(id)) {
			throw new Exception("ProjectEmployee with given id does not exist");
		}
		return projectEmployeeRepo.findById(id).get();
	}

	@Override
	public void updateById(int id, Employee employee, Project project,
	                       String position, LocalDate startDate, LocalDate endDate) throws Exception {

	    if (id < 0 || !projectEmployeeRepo.existsById(id)) {
	        throw new Exception("ProjectEmployee with given id does not exist");
	    }

	    if (employee == null || project == null || position == null || position.isBlank()
	            || startDate == null || endDate == null || endDate.isBefore(startDate)) {
	        throw new Exception("ProjectEmployee data is not valid");
	    }

	    ProjectEmployee pe = projectEmployeeRepo.findById(id)
	            .orElseThrow(() -> new Exception("ProjectEmployee not found"));

	    // Load persistent versions
	    Employee realEmployee = employeeRepo.findById(employee.getIdEmployee())
	            .orElseThrow(() -> new Exception("Employee not found"));

	    Project realProject = projectRepo.findById(project.getIdProject())
	            .orElseThrow(() -> new Exception("Project not found"));

	    pe.setEmployee(realEmployee);
	    pe.setProject(realProject);
	    pe.setPosition(position);
	    pe.setStartDate(startDate);
	    pe.setEndDate(endDate);

	    projectEmployeeRepo.save(pe);
	}


	@Override
	@Transactional
	public void deleteById(int id) throws Exception {
		if (id < 0 || !projectEmployeeRepo.existsById(id)) {
			throw new Exception("ProjectEmployee with given id does not exist");
		}

		ProjectEmployee pe = projectEmployeeRepo.findById(id).get();

		// Remove from employee and project collections if needed
		if (pe.getEmployee() != null) {
			pe.setEmployee(null);
		}
		if (pe.getProject() != null) {
			pe.getProject().getProjectEmployees().remove(pe);
		}

		projectEmployeeRepo.delete(pe);
	}

}
