package lv.venta.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

import lv.venta.model.Employee;
import lv.venta.model.Project;

import lv.venta.model.ProjectEmployee;

public interface ICRUDProjectEmployeeService {

    public abstract void create(Employee employee, Project project, String position, LocalDate startDate, LocalDate endDate) throws Exception;

    public abstract ArrayList<ProjectEmployee> retrieveAll() throws Exception;

    public abstract ProjectEmployee retrieveById(int id) throws Exception;

    public abstract void updateById(int id, Employee employee, Project project, String position, LocalDate startDate, LocalDate endDate) throws Exception;

    public abstract void deleteById(int id) throws Exception;

}
