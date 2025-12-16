package lv.venta.service.impl;

import lv.venta.model.*;
import lv.venta.repo.IEmployeeRepo;
import lv.venta.repo.ILeaveApplicationApprovalRepo;
import lv.venta.repo.ILeaveApplicationRepo;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.service.ILeaveAppApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class LeaveAppApprovalService implements ILeaveAppApprovalService {

	@Autowired
	private ILeaveApplicationApprovalRepo leaveAppApprovalRepo;

	@Autowired
	private IEmployeeRepo employeeRepo;

	@Autowired
	private IProjectEmployeeRepo projectEmployeeRepo;

	@Autowired
	private ILeaveApplicationRepo leaveApplicationRepo;

	@Override
	public void create(LocalDate approvalDate, Boolean isApproved, Employee approver, LeaveApplication leaveApplication,
			ProjectEmployee projectEmployee) throws Exception {

		if (approvalDate == null || approver == null || leaveApplication == null || isApproved == null
				|| projectEmployee == null) {
			throw new Exception("Ievades parametri nevar būt tukši.");
		}

		if (!leaveAppApprovalRepo.existsByApprovalDateAndLeaveApplication(approvalDate, leaveApplication)) {
			LeaveApplicationApproval newLeaveApplicationApproval = new LeaveApplicationApproval(approvalDate,
					isApproved, approver, leaveApplication, projectEmployee, false);
			leaveAppApprovalRepo.save(newLeaveApplicationApproval);
		} else {
			throw new Exception("Šāds iesnieguma apstiprinājums jau eksistē.");
		}
	}

	@Override
	public LeaveApplicationApproval retrieveById(int idLeaveApplicationApproval) throws Exception {
		if (idLeaveApplicationApproval < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		LeaveApplicationApproval lAppApproval = leaveAppApprovalRepo.findById(idLeaveApplicationApproval).get();

		if (lAppApproval.isDeleted()) {
			throw new Exception("Leave Application Approval with given id has been deleted");
		}

		// Approver
		Employee emp = lAppApproval.getApprover();
		if (emp != null && emp.isDeleted()) {
			Employee fakeEmp = new Employee();
			fakeEmp.setName("N/A");
			fakeEmp.setSurname("N/A");
			lAppApproval.setApprover(fakeEmp);
		}

		// LeaveApplication
		LeaveApplication leaveApp = lAppApproval.getLeaveApplication();
		if (leaveApp != null && leaveApp.isDeleted()) {
			LeaveApplication fakeLeaveApp = new LeaveApplication();
			fakeLeaveApp.setIdLeaveApplication(0);
			lAppApproval.setLeaveApplication(fakeLeaveApp);
		}

		// ProjectEmployee
		ProjectEmployee pe = lAppApproval.getProjectEmployee();
		if (pe != null && pe.isDeleted()) {
			ProjectEmployee fakeProjectEmp = new ProjectEmployee();
			fakeProjectEmp.setIdProjectEmployee(0);
			lAppApproval.setProjectEmployee(fakeProjectEmp);
		}

		return lAppApproval;
	}

	@Override
	public List<LeaveApplicationApproval> retrieveAll() throws Exception {
		ArrayList<LeaveApplicationApproval> lAppApproval = new ArrayList<>(leaveAppApprovalRepo.findByDeletedFalse());
		if (lAppApproval.isEmpty()) {
			throw new Exception("Datubāzē nav neviena iesnieguma apstiprinājuma.");
		}

		Employee fakeEmp = new Employee();
		fakeEmp.setName("N/A");
		fakeEmp.setSurname("N/A");

		LeaveApplication fakeLeave = new LeaveApplication();
		fakeLeave.setIdLeaveApplication(0);

		ProjectEmployee fakeProjectEmp = new ProjectEmployee();
		fakeProjectEmp.setIdProjectEmployee(0);

		for (LeaveApplicationApproval app : lAppApproval) {

			// Approver
			Employee emp = app.getApprover();
			if (emp != null && emp.isDeleted()) {
				app.setApprover(fakeEmp);
			}

			// LeaveApplication
			LeaveApplication leave = app.getLeaveApplication();
			if (leave != null && leave.isDeleted()) {
				app.setLeaveApplication(fakeLeave);
			}

			// ProjectEmployee
			ProjectEmployee pe = app.getProjectEmployee();
			if (pe != null && pe.isDeleted()) {
				app.setProjectEmployee(fakeProjectEmp);
			}
		}

		return lAppApproval;
	}

	@Override
	public void updateById(int idLeaveApplicationApproval, Boolean isApproved, Employee approver) throws Exception {
		LeaveApplicationApproval leaveApplicationApproval = retrieveById(idLeaveApplicationApproval);

		leaveApplicationApproval.setApproved(isApproved);
		leaveApplicationApproval.setApprover(approver);
		leaveApplicationApproval.setApprovalDate(LocalDate.now());

		leaveAppApprovalRepo.save(leaveApplicationApproval);
	}

	@Override
	public void deleteById(int idLeaveApplicationApproval) throws Exception {

		if (idLeaveApplicationApproval < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		LeaveApplicationApproval leaveApplicationApproval = retrieveById(idLeaveApplicationApproval);

		leaveApplicationApproval.setDeleted(true);

		leaveAppApprovalRepo.save(leaveApplicationApproval);
	}
}
