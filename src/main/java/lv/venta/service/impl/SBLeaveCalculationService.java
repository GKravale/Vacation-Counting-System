package lv.venta.service.impl;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.SBLeaveApplicationApproval;
import lv.venta.model.SBLeaveCalculation;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveCalculationRepo;
import lv.venta.service.ISBLeaveCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SBLeaveCalculationService implements ISBLeaveCalculationService {

	@Autowired
	private ISBLeaveCalculationRepo sBLeaveCalculationRepo;

	@Override
	public void create(float totalLeaveDays, float remainingLeaveDays, ScienceBaseElection scienceBaseElection)
			throws Exception {
		if (totalLeaveDays < 0 || remainingLeaveDays < 0 || scienceBaseElection == null
				|| remainingLeaveDays > totalLeaveDays) {
			throw new Exception("Ievades parametri ir nepareizi.");
		}
		if (!sBLeaveCalculationRepo.existsByScienceBaseElection(scienceBaseElection)) {
			SBLeaveCalculation newSBLCalculation = new SBLeaveCalculation(totalLeaveDays, remainingLeaveDays,
					scienceBaseElection, false);
			sBLeaveCalculationRepo.save(newSBLCalculation);
		} else {
			throw new Exception("Atvaļinājuma aprēķins zinātnes bāzes ievēlētam darbiniekam " + scienceBaseElection
					+ " " + "jau eksistē.");
		}
	}

	@Override
	public SBLeaveCalculation retrieveById(int idSBLeaveCalculation) throws Exception {
		if (idSBLeaveCalculation < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		SBLeaveCalculation sbLeaveCalculation = sBLeaveCalculationRepo.findById(idSBLeaveCalculation).get();

		// ScienceBaseElection
		ScienceBaseElection sbe = sbLeaveCalculation.getScienceBaseElection();
		if (sbe != null && sbe.isDeleted()) {
			ScienceBaseElection fakeSBE = new ScienceBaseElection();
			fakeSBE.setIdScienceBaseElection(0);
			sbLeaveCalculation.setScienceBaseElection(fakeSBE);
		}

		return sbLeaveCalculation;

	}

	@Override
	public List<SBLeaveCalculation> retrieveAll() throws Exception {
		ArrayList<SBLeaveCalculation> sbLeaveCalculation = new ArrayList<>(sBLeaveCalculationRepo.findByDeletedFalse());
		if (sbLeaveCalculation.isEmpty()) {
			throw new Exception("Datubāzē nav neviena atvaļinājuma aprēķina.");
		}
		ScienceBaseElection fakeSBE = new ScienceBaseElection();
		fakeSBE.setIdScienceBaseElection(0);

		for (SBLeaveCalculation sbLC : sbLeaveCalculation) {

			// ScienceBaseElection
			ScienceBaseElection sbe = sbLC.getScienceBaseElection();
			if (sbe != null && sbe.isDeleted()) {
				sbLC.setScienceBaseElection(fakeSBE);
			}
		}
		
		return sbLeaveCalculation;
	}

	@Override
	public void updateById(int idSBLeaveCalculation, float totalLeaveDays, float remainingLeaveDays) throws Exception {
		SBLeaveCalculation sBLeaveCalculation = retrieveById(idSBLeaveCalculation);

		sBLeaveCalculation.setTotalLeaveDays(totalLeaveDays);
		sBLeaveCalculation.setRemainingLeaveDays(remainingLeaveDays);

		sBLeaveCalculationRepo.save(sBLeaveCalculation);
	}

	@Override
	public void deleteById(int idSBLeaveCalculation) throws Exception {

		if (idSBLeaveCalculation < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		SBLeaveCalculation sBLeaveCalculation = retrieveById(idSBLeaveCalculation);

		sBLeaveCalculation.setDeleted(true);

		sBLeaveCalculationRepo.save(sBLeaveCalculation);
	}

}
