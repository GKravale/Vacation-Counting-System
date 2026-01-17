package lv.venta.service;

import jakarta.transaction.Transactional;
import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;

import java.time.LocalDate;
import java.util.List;

public interface ILeaveApplicationService {

    void create(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate, Employee employee,
                Boolean workOnMovedWorkingDays) throws Exception;

    LeaveApplication retrieveById(int idLeaveApplication) throws Exception;

    List<LeaveApplication> retrieveAll() throws Exception;

    void updateById(int idLeaveApplication, LocalDate leaveStartDate, LocalDate leaveEndDate) throws Exception;

    void deleteById(int idLeaveApplication) throws Exception;

    void approveLeaveApplication(int leaveApplicationId, int approverId, boolean approved,
                                 String rejectionReason) throws Exception;

    @Transactional
    void createLeaveOrdersFromApprovedApplication(int leaveApplicationId) throws Exception;

}
