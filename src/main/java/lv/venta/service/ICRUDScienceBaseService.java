package lv.venta.service;

import java.util.ArrayList;

import lv.venta.model.Employee;
import lv.venta.model.ScienceBase;
import lv.venta.model.StructuralUnit;

public interface ICRUDScienceBaseService {

	public abstract void create(String positionTitle, StructuralUnit structuralUnit, Employee approver)
			throws Exception;

	public abstract ArrayList<ScienceBase> retrieveAll() throws Exception;

	public abstract ScienceBase retrieveById(int id) throws Exception;

	public abstract void updateById(int id, String positionTitle, StructuralUnit structuralUnit, Employee approver) throws Exception;

	public abstract void deleteById(int id) throws Exception;

}
