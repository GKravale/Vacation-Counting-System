package lv.venta.service;

import java.time.LocalDate;
import java.util.ArrayList;

import lv.venta.model.Employee;
import lv.venta.model.Project;

public interface ICRUDProjectService {

	public abstract void create(String title, String number, LocalDate startDate, LocalDate endDate,
			Employee leaveApprover) throws Exception;

	public abstract ArrayList<Project> retrieveAll() throws Exception;

	public abstract Project retrieveById(int id) throws Exception;

	public abstract void updateById(int id, String title, String number, LocalDate startDate, LocalDate endDate,
			Employee leaveApprover) throws Exception;

	public abstract void deleteById(int id) throws Exception;

}
