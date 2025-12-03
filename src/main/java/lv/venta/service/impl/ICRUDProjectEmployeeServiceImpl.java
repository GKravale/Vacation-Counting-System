package lv.venta.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.Employee;
import lv.venta.model.Project;
import lv.venta.model.ProjectEmployee;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.service.ICRUDProjectEmployeeService;

@Service
public class ICRUDProjectEmployeeServiceImpl implements ICRUDProjectEmployeeService {

    @Autowired
    private IProjectEmployeeRepo projectEmployeeRepo;

    @Override
    public void create(String position, LocalDate startDate, LocalDate endDate,
                       Collection<Employee> employees, Collection<Project> projects) throws Exception {
        if (position == null || position.isBlank() || startDate == null || endDate == null || endDate.isBefore(startDate)) {
            throw new Exception("ProjectEmployee data is not valid");
        }

        ProjectEmployee pe = new ProjectEmployee();
        pe.setPosition(position);
        pe.setStartDate(startDate);
        pe.setEndDate(endDate);
        if (employees != null) pe.setEmployee(employees);
        if (projects != null) pe.setProject(projects);

        projectEmployeeRepo.save(pe);
    }

    @Override
    public ArrayList<ProjectEmployee> retrieveAll() throws Exception {
        ArrayList<ProjectEmployee> list = new ArrayList<>(projectEmployeeRepo.findAll());
        if (list.isEmpty()) throw new Exception("No ProjectEmployees found");
        return list;
    }

    @Override
    public ProjectEmployee retrieveById(int id) throws Exception {
        if (id < 0 || !projectEmployeeRepo.existsById(id)) {
            throw new Exception("ProjectEmployee with given id does not exist");
        }
        return projectEmployeeRepo.findById(id).get();
    }

    @Override
    public void updateById(int id, String position, LocalDate startDate, LocalDate endDate,
                           Collection<Employee> employees, Collection<Project> projects) throws Exception {
        if (id < 0 || !projectEmployeeRepo.existsById(id)) {
            throw new Exception("ProjectEmployee with given id does not exist");
        }
        if (position == null || position.isBlank() || startDate == null || endDate == null || endDate.isBefore(startDate)) {
            throw new Exception("ProjectEmployee data is not valid");
        }

        ProjectEmployee pe = projectEmployeeRepo.findById(id).get();
        pe.setPosition(position);
        pe.setStartDate(startDate);
        pe.setEndDate(endDate);
        if (employees != null) pe.setEmployee(employees);
        if (projects != null) pe.setProject(projects);

        projectEmployeeRepo.save(pe);
    }

    @Override
    @Transactional
    public void deleteById(int id) throws Exception {
        if (id < 0 || !projectEmployeeRepo.existsById(id)) {
            throw new Exception("ProjectEmployee with given id does not exist");
        }

        ProjectEmployee pe = projectEmployeeRepo.findById(id).get();

        pe.setEmployee(null);
        pe.setProject(null);

        projectEmployeeRepo.delete(pe);
    }
}
