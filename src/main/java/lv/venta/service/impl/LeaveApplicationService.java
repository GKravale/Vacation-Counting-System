package lv.venta.service.impl;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.Status;
import lv.venta.repo.ILeaveApplicationRepo;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class LeaveApplicationService implements ILeaveApplicationService {

    @Autowired
    private ILeaveApplicationRepo leaveApplicationRepo;

    @Override
    public void create(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate,
                       Boolean isApprovedByAll, Employee employee, Status status) throws Exception {

        if (leaveStartDate == null || leaveEndDate == null || applicationDate == null || isApprovedByAll == null) {
            throw new Exception("Ievades parametri nevar būt tukši.");
        }

        if (!leaveApplicationRepo.existsByLeaveStartDateAndLeaveEndDateAndEmployee(leaveStartDate, leaveEndDate,
                employee)) {
            LeaveApplication newLeaveApplication = new LeaveApplication(leaveStartDate, leaveEndDate, applicationDate
                    , isApprovedByAll, employee, status, false);
            leaveApplicationRepo.save(newLeaveApplication);
        } else {
            throw new Exception("Šāds iesniegums jau eksistē.");
        }
    }

    @Override
    public LeaveApplication retrieveById(int idLeaveApplication) throws Exception {

        if (idLeaveApplication < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }
        
        LeaveApplication lApp = leaveApplicationRepo.findById(idLeaveApplication).get();
        if(lApp.isDeleted()) {
        	throw new Exception("Leave Application with given id has been deleted");
        }
        
        Employee emp = lApp.getEmployee();
        if(emp != null && emp.isDeleted()) {
        	Employee fakeEmp = new Employee();
    		fakeEmp.setName("N/A");
    		fakeEmp.setSurname("N/A");
    		lApp.setEmployee(fakeEmp);
        }

        return lApp;
    }

    @Override
    public List<LeaveApplication> retrieveAll() throws Exception {
        ArrayList<LeaveApplication> lApp = new ArrayList<>(leaveApplicationRepo.findByDeletedFalse());
    	if (lApp.isEmpty()) {
            throw new Exception("Datubāzē nav neviena iesnieguma.");
        }
    	
        for (LeaveApplication leaveApp : lApp) {
        	Employee emp = leaveApp.getEmployee();
        	if(emp != null && emp.isDeleted()) {
        		Employee fakeEmp = new Employee();
        		fakeEmp.setName("N/A");
        		fakeEmp.setSurname("N/A");
        		leaveApp.setEmployee(fakeEmp);
        	}
        }
        
        return lApp;
    }

    @Override
    public void updateById(int idLeaveApplication, LocalDate leaveStartDate,
                           LocalDate leaveEndDate) throws Exception {
        LeaveApplication leaveApplication = retrieveById(idLeaveApplication);

        leaveApplication.setLeaveStartDate(leaveStartDate);
        leaveApplication.setLeaveEndDate(leaveEndDate);
        leaveApplication.setApplicationDate(LocalDate.now());

        //TODO status

        leaveApplicationRepo.save(leaveApplication);

    }

    @Override
    public void deleteById(int idLeaveApplication) throws Exception {

        if (idLeaveApplication < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        LeaveApplication leaveApplication = retrieveById(idLeaveApplication);

        leaveApplication.setDeleted(true);

        leaveApplicationRepo.save(leaveApplication);
    }

}
