package lv.venta.service;

import java.util.ArrayList;

import lv.venta.model.Department;

public interface ICRUDDepartmentService {
	
	public abstract void create(String title) throws Exception;

	public abstract ArrayList<Department> retrieveAll() throws Exception;
	
	public abstract Department retrieveById(int id) throws Exception;
	
	public abstract void updateById(int id, String title) throws Exception;
	
	public abstract void deleteById(int id) throws Exception;
	
}
