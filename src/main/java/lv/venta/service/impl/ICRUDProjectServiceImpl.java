package lv.venta.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.Employee;
import lv.venta.model.Project;
import lv.venta.repo.IProjectRepo;
import lv.venta.service.ICRUDProjectService;

@Service
public class ICRUDProjectServiceImpl implements ICRUDProjectService {

	@Autowired
	private IProjectRepo projectRepo;

	@Override
	public void create(String title, String number, LocalDate startDate, LocalDate endDate, Employee leaveApprover)
			throws Exception {
		if (title == null || title.isBlank() || number == null || number.isBlank() || startDate == null
				|| endDate == null || endDate.isBefore(startDate) || leaveApprover == null) {
			throw new Exception("Project data is not valid");
		}

		Project project = new Project();
		project.setTitle(title);
		project.setNumber(number);
		project.setStartDate(startDate);
		project.setEndDate(endDate);
		project.setLeaveApprover(leaveApprover);

		projectRepo.save(project);
	}

	@Override
	public ArrayList<Project> retrieveAll() throws Exception {
		ArrayList<Project> projects = new ArrayList<>(projectRepo.findByDeletedFalse());
		if (projects.isEmpty()) {
			throw new Exception("No projects found");
		}
		
		for (Project project : projects) {
	        Employee leaveApprover = project.getLeaveApprover();
	        if (leaveApprover != null && leaveApprover.isDeleted()) {
	            Employee fakeEmp = new Employee();
	            fakeEmp.setName("N/A");
	            fakeEmp.setSurname("N/A");
	            project.setLeaveApprover(fakeEmp);
	        }
	    }
		
		return projects;
	}

	@Override
	public Project retrieveById(int id) throws Exception {
		if (id < 0 || !projectRepo.existsById(id)) {
			throw new Exception("Project with given id does not exist");
		}
		
		Project project = projectRepo.findById(id).get();

	    if (project.isDeleted()) {
	        throw new Exception("Project with given id has been deleted");
	    }

	    Employee leaveApprover = project.getLeaveApprover();
	    if (leaveApprover != null && leaveApprover.isDeleted()) {
	        Employee fakeEmp = new Employee("N/A", "N/A", null, "N/A", false);
	        project.setLeaveApprover(fakeEmp);
	    }

	    return project;
	}

	@Override
	public void updateById(int id, String title, String number, LocalDate startDate, LocalDate endDate,
			Employee leaveApprover) throws Exception {
		if (id < 0 || !projectRepo.existsById(id)) {
			throw new Exception("Project with given id does not exist");
		}
		if (title == null || title.isBlank() || number == null || number.isBlank() || startDate == null
				|| endDate == null || endDate.isBefore(startDate) || leaveApprover == null) {
			throw new Exception("Project data is not valid");
		}

		Project project = projectRepo.findById(id).get();
		project.setTitle(title);
		project.setNumber(number);
		project.setStartDate(startDate);
		project.setEndDate(endDate);
		project.setLeaveApprover(leaveApprover);

		projectRepo.save(project);
	}

	@Override
	@Transactional
	public void deleteById(int id) throws Exception {
		if (id < 0 || !projectRepo.existsById(id)) {
			throw new Exception("Project with given id does not exist");
		}

		Project project = projectRepo.findById(id).get();
		project.setDeleted(true);
		projectRepo.save(project);
		
	}

}
