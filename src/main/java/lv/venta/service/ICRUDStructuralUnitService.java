package lv.venta.service;

import java.util.ArrayList;

import lv.venta.model.StructuralUnit;

public interface ICRUDStructuralUnitService {

	public abstract void create(String title) throws Exception;

	public abstract ArrayList<StructuralUnit> retrieveAll() throws Exception;

	public abstract StructuralUnit retrieveById(int id) throws Exception;

	public abstract void updateById(int id, String title) throws Exception;

	public abstract void deleteById(int id) throws Exception;

}
