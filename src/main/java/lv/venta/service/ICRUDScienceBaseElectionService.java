package lv.venta.service;

import java.time.LocalDate;
import java.util.ArrayList;

import lv.venta.model.Employee;
import lv.venta.model.ScienceBase;
import lv.venta.model.ScienceBaseElection;

public interface ICRUDScienceBaseElectionService {

	public abstract void create(ScienceBase scienceBase, Employee employee, LocalDate startDate, LocalDate endDate)
			throws Exception;

	public abstract ArrayList<ScienceBaseElection> retrieveAll() throws Exception;

	public abstract ScienceBaseElection retrieveById(int id) throws Exception;

	public abstract void updateById(int id, ScienceBase scienceBase, Employee employee, LocalDate startDate, LocalDate endDate)
			throws Exception;

	public abstract void deleteById(int id) throws Exception;

}
