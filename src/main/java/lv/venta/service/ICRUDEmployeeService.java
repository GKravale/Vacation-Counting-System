package lv.venta.service;

import java.util.ArrayList;

import lv.venta.model.Department;
import lv.venta.model.Employee;

public interface ICRUDEmployeeService {

	public abstract void create(String name, String surname, Department department, String epasts) throws Exception;
	
	public abstract ArrayList<Employee> retrieveAll() throws Exception;
	
	public abstract Employee retrieveById(int id) throws Exception;
	
	public abstract void updateById(int id, String name, String surname, Department department) throws Exception;
	
	public abstract void deleteById(int id) throws Exception;
	
}
