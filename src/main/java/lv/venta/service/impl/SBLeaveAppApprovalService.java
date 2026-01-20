package lv.venta.service.impl;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.SBLeaveApplicationApproval;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveApplicationApprovalRepo;
import lv.venta.service.ISBLeaveAppApprovalService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SBLeaveAppApprovalService implements ISBLeaveAppApprovalService {

    private final ISBLeaveApplicationApprovalRepo sBLeaveAppApprovalRepo;

    public SBLeaveAppApprovalService(ISBLeaveApplicationApprovalRepo sbLeaveAppApprovalRepo) {
        this.sBLeaveAppApprovalRepo = sbLeaveAppApprovalRepo;
    }

	@Override
	public void create(LocalDate approvalDate, Boolean isApproved, Employee approver, LeaveApplication leaveApplication,
			ScienceBaseElection scienceBaseElection) throws Exception {

		if (approvalDate == null || approver == null || leaveApplication == null || isApproved == null
				|| scienceBaseElection == null) {
			throw new Exception("Ievades parametri nevar būt tukši.");
		}

		if (!sBLeaveAppApprovalRepo.existsByApprovalDateAndLeaveApplication(approvalDate, leaveApplication)) {
			SBLeaveApplicationApproval newSBLeaveApplicationApproval = new SBLeaveApplicationApproval(approvalDate,
					isApproved, approver, leaveApplication, scienceBaseElection, false);
			sBLeaveAppApprovalRepo.save(newSBLeaveApplicationApproval);
		} else {
			throw new Exception("Šāds iesnieguma apstiprinājums jau eksistē.");
		}
	}

	@Override
	public SBLeaveApplicationApproval retrieveById(int idSBLeaveApplicationApproval) throws Exception {
		if (idSBLeaveApplicationApproval < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		SBLeaveApplicationApproval sbLeaveAppApproval = sBLeaveAppApprovalRepo.findById(idSBLeaveApplicationApproval)
				.get();

		if (sbLeaveAppApproval.isDeleted()) {
			throw new Exception("Science Base Leave Application Approval with given id has been deleted");
		}

		// Approver
		Employee emp = sbLeaveAppApproval.getApprover();
		if (emp != null && emp.isDeleted()) {
			Employee fakeEmp = new Employee();
			fakeEmp.setName("N/A");
			fakeEmp.setSurname("N/A");
			sbLeaveAppApproval.setApprover(fakeEmp);
		}

		// LeaveApplication
		LeaveApplication leaveApp = sbLeaveAppApproval.getLeaveApplication();
		if (leaveApp != null && leaveApp.isDeleted()) {
			LeaveApplication fakeLeaveApp = new LeaveApplication();
			fakeLeaveApp.setIdLeaveApplication(0);
			sbLeaveAppApproval.setLeaveApplication(fakeLeaveApp);
		}

		// ScienceBaseElection
		ScienceBaseElection sbe = sbLeaveAppApproval.getScienceBaseElection();
		if (sbe != null && sbe.isDeleted()) {
			ScienceBaseElection fakeSBE = new ScienceBaseElection();
			fakeSBE.setIdScienceBaseElection(0);
			sbLeaveAppApproval.setScienceBaseElection(fakeSBE);
		}

		return sbLeaveAppApproval;

	}

	@Override
	public List<SBLeaveApplicationApproval> retrieveAll() throws Exception {
		ArrayList<SBLeaveApplicationApproval> sbLeaveApplicationApproval = new ArrayList<>(
				sBLeaveAppApprovalRepo.findByDeletedFalse());
		if (sbLeaveApplicationApproval.isEmpty()) {
			throw new Exception("Datubāzē nav neviena iesnieguma apstiprinājuma.");
		}

		Employee fakeEmp = new Employee();
		fakeEmp.setName("N/A");
		fakeEmp.setSurname("N/A");

		LeaveApplication fakeLeave = new LeaveApplication();
		fakeLeave.setIdLeaveApplication(0);

		ScienceBaseElection fakeSBE = new ScienceBaseElection();
		fakeSBE.setIdScienceBaseElection(0);

		for (SBLeaveApplicationApproval sbLAA : sbLeaveApplicationApproval) {

			// Approver
			Employee emp = sbLAA.getApprover();
			if (emp != null && emp.isDeleted()) {
				sbLAA.setApprover(fakeEmp);
			}

			// LeaveApplication
			LeaveApplication leave = sbLAA.getLeaveApplication();
			if (leave != null && leave.isDeleted()) {
				sbLAA.setLeaveApplication(fakeLeave);
			}

			// ScienceBaseElection
			ScienceBaseElection sbe = sbLAA.getScienceBaseElection();
			if (sbe != null && sbe.isDeleted()) {
				sbLAA.setScienceBaseElection(fakeSBE);
			}
		}

		return sbLeaveApplicationApproval;
	}

	@Override
	public void updateById(int idSBLeaveApplicationApproval, Boolean isApproved, Employee approver) throws Exception {
		SBLeaveApplicationApproval sbLeaveApplicationApproval = retrieveById(idSBLeaveApplicationApproval);

		sbLeaveApplicationApproval.setApproved(isApproved);
		sbLeaveApplicationApproval.setApprover(approver);
		sbLeaveApplicationApproval.setApprovalDate(LocalDate.now());

		sBLeaveAppApprovalRepo.save(sbLeaveApplicationApproval);
	}

	@Override
	public void deleteById(int idSBLeaveApplicationApproval) throws Exception {

		if (idSBLeaveApplicationApproval < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		SBLeaveApplicationApproval sbLeaveApplicationApproval = retrieveById(idSBLeaveApplicationApproval);

		sbLeaveApplicationApproval.setDeleted(true);

		sBLeaveAppApprovalRepo.save(sbLeaveApplicationApproval);
	}

}
