package lv.venta.service;

import java.util.ArrayList;
import java.util.Collection;

import lv.venta.model.Department;
import lv.venta.model.Employee;

public interface ICRUDDepartmentService {
	
	public abstract void create(String title) throws Exception;

	public abstract ArrayList<Department> retrieveAll() throws Exception;
	
	public abstract Department retrieveById(int id) throws Exception;
	
	public abstract void updateById(int id, String title) throws Exception;
	
	public abstract void deleteById(int id, boolean deleted) throws Exception;
	
}
