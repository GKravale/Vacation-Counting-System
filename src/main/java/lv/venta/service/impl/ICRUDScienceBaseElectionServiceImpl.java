package lv.venta.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lv.venta.model.Employee;
import lv.venta.model.ScienceBase;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.IScienceBaseElectionRepo;
import lv.venta.service.ICRUDScienceBaseElectionService;

@Service
public class ICRUDScienceBaseElectionServiceImpl implements ICRUDScienceBaseElectionService {

	@Autowired
	private IScienceBaseElectionRepo scienceBaseElectionRepo;

	@Override
	public void create(ScienceBase scienceBase, Employee employee, LocalDate startDate, LocalDate endDate)
			throws Exception {
		if (scienceBase == null || employee == null || startDate == null || endDate == null
				|| endDate.isBefore(startDate)) {
			throw new Exception("ScienceBaseElection data is not valid");
		}

		ScienceBaseElection sbe = new ScienceBaseElection();
		sbe.setScienceBase(scienceBase);
		sbe.setEmployee(employee);
		sbe.setStartDate(startDate);
		sbe.setEndDate(endDate);

		scienceBaseElectionRepo.save(sbe);
	}

	@Override
	public ArrayList<ScienceBaseElection> retrieveAll() throws Exception {
		ArrayList<ScienceBaseElection> all = new ArrayList<>(scienceBaseElectionRepo.findByDeletedFalse());
		if (all.isEmpty()) {
			throw new Exception("No ScienceBaseElection entries found");
		}
		
		for (ScienceBaseElection sbe : all) {
	        Employee emp = sbe.getEmployee();
	        if (emp != null && emp.isDeleted()) {
	            Employee fakeEmp = new Employee();
	            fakeEmp.setName("N/A");
	            fakeEmp.setSurname("N/A");
	            sbe.setEmployee(fakeEmp);
	        }

	        ScienceBase sb = sbe.getScienceBase();
	        if (sb != null && sb.isDeleted()) {
	            ScienceBase fakeSb = new ScienceBase();
	            fakeSb.setPositionTitle("N/A");
	            sbe.setScienceBase(fakeSb);
	        }
	    }
		
		return all;
	}

	@Override
	public ScienceBaseElection retrieveById(int id) throws Exception {
		if (id < 0 || !scienceBaseElectionRepo.existsById(id)) {
			throw new Exception("ScienceBaseElection with given id does not exist");
		}
		
		ScienceBaseElection sbe = scienceBaseElectionRepo.findById(id).get();

	    if (sbe.isDeleted()) {
	        throw new Exception("ScienceBaseElection with given id has been deleted");
	    }

	    Employee emp = sbe.getEmployee();
	    if (emp != null && emp.isDeleted()) {
	        Employee fakeEmp = new Employee("N/A", "N/A", null, "N/A", false);
	        sbe.setEmployee(fakeEmp);
	    }

	    ScienceBase sb = sbe.getScienceBase();
	    if (sb != null && sb.isDeleted()) {
	        ScienceBase fakeSb = new ScienceBase();
	        fakeSb.setPositionTitle("N/A");
	        sbe.setScienceBase(fakeSb);
	    }

	    return sbe;
	}

	@Override
	public void updateById(int id, ScienceBase scienceBase, Employee employee, LocalDate startDate, LocalDate endDate)
			throws Exception {
		if (id < 0 || !scienceBaseElectionRepo.existsById(id)) {
			throw new Exception("ScienceBaseElection with given id does not exist");
		}
		if (scienceBase == null || employee == null || startDate == null || endDate == null
				|| endDate.isBefore(startDate)) {
			throw new Exception("ScienceBaseElection data is not valid");
		}

		ScienceBaseElection sbe = scienceBaseElectionRepo.findById(id).get();
		sbe.setScienceBase(scienceBase);
		sbe.setEmployee(employee);
		sbe.setStartDate(startDate);
		sbe.setEndDate(endDate);

		scienceBaseElectionRepo.save(sbe);
	}

	@Override
	@Transactional
	public void deleteById(int id) throws Exception {
		if (id < 0 || !scienceBaseElectionRepo.existsById(id)) {
			throw new Exception("ScienceBaseElection with given id does not exist");
		}

		ScienceBaseElection sbe = scienceBaseElectionRepo.findById(id).get();
		sbe.setDeleted(true);
		scienceBaseElectionRepo.save(sbe);
		
	}

}
