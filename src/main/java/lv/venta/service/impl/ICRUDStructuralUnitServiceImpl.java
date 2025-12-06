package lv.venta.service.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.StructuralUnit;
import lv.venta.repo.IStructuralUnitRepo;
import lv.venta.service.ICRUDStructuralUnitService;

@Service
public class ICRUDStructuralUnitServiceImpl implements ICRUDStructuralUnitService {

	@Autowired
	private IStructuralUnitRepo structuralUnitRepo;

	@Override
	public void create(String title) throws Exception {
		if (title == null || title.isBlank()) {
			throw new Exception("StructuralUnit data is not valid");
		}
		
		if(structuralUnitRepo.existsByTitle(title)) {
			throw new Exception("A structural unit with this title already exists.");
		}

		StructuralUnit su = new StructuralUnit();
		su.setTitle(title);

		structuralUnitRepo.save(su);
	}

	@Override
	public ArrayList<StructuralUnit> retrieveAll() throws Exception {
		ArrayList<StructuralUnit> all = new ArrayList<>(structuralUnitRepo.findByDeletedFalse());
		if (all.isEmpty()) {
			throw new Exception("No StructuralUnit entries found");
		}
		return all;
	}

	@Override
	public StructuralUnit retrieveById(int id) throws Exception {
		if (id < 0 || !structuralUnitRepo.existsById(id)) {
			throw new Exception("StructuralUnit with given id does not exist");
		}

	    StructuralUnit su = structuralUnitRepo.findById(id).get();

	    if (su.isDeleted()) {
	        throw new Exception("StructuralUnit with given id has been deleted");
	    }

	    return su;
	}

	@Override
	public void updateById(int id, String title) throws Exception {
		if (id < 0 || !structuralUnitRepo.existsById(id)) {
	        throw new Exception("StructuralUnit with given id does not exist");
	    }
	    if (title == null || title.isBlank()) {
	        throw new Exception("StructuralUnit title is not valid");
	    }

	    StructuralUnit su = structuralUnitRepo.findById(id).get();

	    if (su.isDeleted()) {
	        throw new Exception("Cannot update a deleted StructuralUnit");
	    }

	    su.setTitle(title);
	    structuralUnitRepo.save(su);
	}

	@Override
	@Transactional
	public void deleteById(int id) throws Exception {
		if (id < 0 || !structuralUnitRepo.existsById(id)) {
			throw new Exception("StructuralUnit with given id does not exist");
		}

		StructuralUnit su = structuralUnitRepo.findById(id).get();
		su.setDeleted(true);
		structuralUnitRepo.save(su);
	}

}
