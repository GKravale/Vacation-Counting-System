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
		ArrayList<ScienceBaseElection> all = new ArrayList<>(scienceBaseElectionRepo.findAll());
		if (all.isEmpty()) {
			throw new Exception("No ScienceBaseElection entries found");
		}
		return all;
	}

	@Override
	public ScienceBaseElection retrieveById(int id) throws Exception {
		if (id < 0 || !scienceBaseElectionRepo.existsById(id)) {
			throw new Exception("ScienceBaseElection with given id does not exist");
		}
		return scienceBaseElectionRepo.findById(id).get();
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

		// Atvieno saites, ja nepieciešams (nav jāmaina Employee klase)
		sbe.setEmployee(null);
		sbe.setScienceBase(null);

		scienceBaseElectionRepo.delete(sbe);
	}

}
