package lv.venta.service.impl;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.repo.ILeaveApplicationRepo;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeaveApplicationService implements ILeaveApplicationService {

    @Autowired
    private ILeaveApplicationRepo leaveApplicationRepo;

    @Override
    public void create(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate,
                       Boolean isApprovedByAll, Employee employee) throws Exception {

        if (leaveStartDate == null || leaveEndDate == null || applicationDate == null || isApprovedByAll == null) {
            throw new Exception("Ievades parametri nevar būt tukši.");
        }

        if (leaveStartDate.isBefore(LocalDate.now()) || leaveEndDate.isBefore(LocalDate.now()) || applicationDate.isBefore(LocalDate.now())) {
            throw new Exception("Datumi nevar būt pagātnē.");
        }

        if (!leaveApplicationRepo.existsByLeaveStartDateAndLeaveEndDateAndEmployee(leaveStartDate, leaveEndDate,
                employee)) {
            LeaveApplication newLeaveApplication = new LeaveApplication(leaveStartDate, leaveEndDate, applicationDate
                    , isApprovedByAll, employee);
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

        return leaveApplicationRepo.findById(idLeaveApplication).orElseThrow(() -> new Exception("Iesniegums ar ID: " + idLeaveApplication + " neeksistē"));
    }

    @Override
    public List<LeaveApplication> retrieveAll() throws Exception {
        if (leaveApplicationRepo.count() == 0) {
            throw new Exception("Datubāzē nav neviena iesnieguma.");
        }
        return leaveApplicationRepo.findAll();
    }

    @Override
    public void updateById(int idLeaveApplication, LocalDate leaveStartDate, LocalDate leaveEndDate) throws Exception {
        LeaveApplication leaveApplication = retrieveById(idLeaveApplication);

        leaveApplication.setLeaveStartDate(leaveStartDate);
        leaveApplication.setLeaveEndDate(leaveEndDate);

        //TODO iesnieguma datumam arī vajadzētu būt updeitotam

        leaveApplicationRepo.save(leaveApplication);

    }

    @Override
    public void deleteById(int idLeaveApplication) throws Exception {

        if (idLeaveApplication < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        LeaveApplication leaveApplication = retrieveById(idLeaveApplication);

        //TODO  nevar izdzēst iesniegumu, kurš jau ir apstiprināts, soft delete

        leaveApplicationRepo.delete(leaveApplication);
    }

}
