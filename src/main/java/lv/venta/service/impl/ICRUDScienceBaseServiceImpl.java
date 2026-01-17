package lv.venta.service.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.Employee;
import lv.venta.model.ScienceBase;
import lv.venta.model.StructuralUnit;
import lv.venta.repo.IScienceBaseRepo;
import lv.venta.service.ICRUDScienceBaseService;

@Service
public class ICRUDScienceBaseServiceImpl implements ICRUDScienceBaseService {

	@Autowired
	private IScienceBaseRepo scienceBaseRepo;

	@Override
	public void create(String positionTitle, StructuralUnit structuralUnit, Employee approver) throws Exception {
		if (positionTitle == null || positionTitle.isBlank() || structuralUnit == null || approver == null) {
			throw new Exception("ScienceBase data is not valid");
		}

		ScienceBase sb = new ScienceBase();
		sb.setPositionTitle(positionTitle);
		sb.setStructuralUnit(structuralUnit);
		sb.setApprover(approver);

		scienceBaseRepo.save(sb);
	}

	@Override
	public ArrayList<ScienceBase> retrieveAll() throws Exception {
		ArrayList<ScienceBase> all = new ArrayList<>(scienceBaseRepo.findByDeletedFalse());
		if (all.isEmpty()) {
			throw new Exception("No ScienceBase entries found");
		}
		
		for (ScienceBase sb : all) {
            if (sb.getStructuralUnit() != null && sb.getStructuralUnit().isDeleted()) {
                sb.setStructuralUnit(new StructuralUnit("N/A", true));
            }
            if (sb.getApprover() != null && sb.getApprover().isDeleted()) {
                sb.setApprover(new Employee("N/A", "N/A", null, "N/A", false));
            }
        }
		
		return all;
	}

	@Override
	public ScienceBase retrieveById(int id) throws Exception {
		if (id < 0 || !scienceBaseRepo.existsById(id)) {
			throw new Exception("ScienceBase with given id does not exist");
		}
		
		ScienceBase sb = scienceBaseRepo.findById(id).get();

	    if (sb.isDeleted()) {
	        throw new Exception("ScienceBase with given id has been deleted");
	    }

	    if (sb.getStructuralUnit() != null && sb.getStructuralUnit().isDeleted()) {
	        sb.setStructuralUnit(new StructuralUnit("N/A", true));
	    }

	    if (sb.getApprover() != null && sb.getApprover().isDeleted()) {
	        sb.setApprover(new Employee("N/A", "N/A", null, "N/A", false));
	    }

	    return sb;
	}

	@Override
	public void updateById(int id, String positionTitle, StructuralUnit structuralUnit, Employee approver)
			throws Exception {
		if (id < 0 || !scienceBaseRepo.existsById(id)) {
			throw new Exception("ScienceBase with given id does not exist");
		}
		if (positionTitle == null || positionTitle.isBlank() || structuralUnit == null || approver == null) {
			throw new Exception("ScienceBase data is not valid");
		}

		ScienceBase sb = scienceBaseRepo.findById(id).get();
		sb.setPositionTitle(positionTitle);
		sb.setStructuralUnit(structuralUnit);
		sb.setApprover(approver);

		scienceBaseRepo.save(sb);
	}

	@Override
	@Transactional
	public void deleteById(int id) throws Exception {
		if (id < 0 || !scienceBaseRepo.existsById(id)) {
			throw new Exception("ScienceBase with given id does not exist");
		}

		ScienceBase sb = scienceBaseRepo.findById(id).get();
		sb.setDeleted(true);
		scienceBaseRepo.save(sb);
		
	}

}
