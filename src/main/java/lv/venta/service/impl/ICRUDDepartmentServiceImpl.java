package lv.venta.service.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lv.venta.model.Department;
import lv.venta.repo.IDepartmentRepo;
import lv.venta.service.ICRUDDepartmentService;

@Service
public class ICRUDDepartmentServiceImpl implements ICRUDDepartmentService {

	@Autowired
	IDepartmentRepo departmentRepo;

	@Override
	public void create(String title) throws Exception {
		if (title == null) {
			throw new Exception("Department data is not valid");
		}
		if (departmentRepo.existsByTitle(title)) {
			throw new Exception("A department with this title already exists.");
		}

		Department newDepartment = new Department(title, false);
		departmentRepo.save(newDepartment);
	}

	@Override
	public ArrayList<Department> retrieveAll() throws Exception {
		ArrayList<Department> departments = new ArrayList<>(departmentRepo.findByDeletedFalse());
		if (departments.isEmpty()) {
			throw new Exception("No departments found");
		}
		return departments;
	}

	@Override
	public Department retrieveById(int id) throws Exception {
		if (id < 0 || !departmentRepo.existsById(id)) {
			throw new Exception("Department with given id does not exist");
		}
		
		Department dep = departmentRepo.findById(id).get();

	    if (dep.isDeleted()) {
	        throw new Exception("Department with given id has been deleted");
	    }
		
		return departmentRepo.findById(id).get();
	}

	@Override
	public void updateById(int id, String title) throws Exception {
		if (id < 0 || !departmentRepo.existsById(id)) {
			throw new Exception("Department with given id does not exist");
		}
		if (title == null || title.isBlank()) {
			throw new Exception("Department title is not valid");
		}
		
		Department existing = departmentRepo.findByTitle(title);
	    if (existing != null && existing.getIdDepartment() != id) {
	        throw new Exception("Another department with this title already exists.");
	    }
		
		Department department = departmentRepo.findById(id).get();
		department.setTitle(title);

		departmentRepo.save(department);

	}

	@Override
	public void deleteById(int id) throws Exception {
		if (id < 0 || !departmentRepo.existsById(id)) {
			throw new Exception("Department with given id does not exist");
		}
		Department department = departmentRepo.findById(id).get();
		department.setDeleted(true);
		departmentRepo.save(department);

	}

}
