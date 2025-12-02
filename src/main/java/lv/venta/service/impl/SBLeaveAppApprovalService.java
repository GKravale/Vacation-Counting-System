package lv.venta.service.impl;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.SBLeaveApplicationApproval;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveApplicationApprovalRepo;
import lv.venta.service.ISBLeaveAppApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SBLeaveAppApprovalService implements ISBLeaveAppApprovalService {

    @Autowired
    private ISBLeaveApplicationApprovalRepo sBLeaveAppApprovalRepo;

    @Override
    public void create(LocalDate approvalDate, Boolean isApproved, Employee approver,
                       LeaveApplication leaveApplication, ScienceBaseElection scienceBaseElection) throws Exception {

        if (approvalDate == null || approver == null || leaveApplication == null || isApproved == null || scienceBaseElection == null) {
            throw new Exception("Ievades parametri nevar būt tukši.");
        }

        if (approvalDate.isBefore(LocalDate.now())) {
            throw new Exception("Datums nevar būt pagātnē.");
        }

        if (!sBLeaveAppApprovalRepo.existsByApprovalDateAndLeaveApplication(approvalDate, leaveApplication)) {
            SBLeaveApplicationApproval newSBLeaveApplicationApproval = new SBLeaveApplicationApproval(approvalDate,
                    isApproved, approver, leaveApplication, scienceBaseElection);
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
        return sBLeaveAppApprovalRepo.findById(idSBLeaveApplicationApproval).orElseThrow(() -> new Exception(
                "Iesnieguma apstiprinājums ar ID: " + idSBLeaveApplicationApproval + " neeksistē"));
    }

    @Override
    public List<SBLeaveApplicationApproval> retrieveAll() throws Exception {
        if (sBLeaveAppApprovalRepo.count() == 0) {
            throw new Exception("Datubāzē nav neviena iesnieguma apstiprinājuma.");
        }
        return sBLeaveAppApprovalRepo.findAll();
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

        //TODO soft delete?

        sBLeaveAppApprovalRepo.delete(sbLeaveApplicationApproval);
    }

}
