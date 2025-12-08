package lv.venta.service;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveOrder;

import java.time.LocalDate;
import java.util.List;

public interface IProjectLeaveOrderService {
    void create(String orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate,
                LocalDate periodEndDate, ProjectEmployee projectEmployee) throws Exception;

    ProjectLeaveOrder retrieveById(int idProjectLeaveOrder) throws Exception;

    List<ProjectLeaveOrder> retrieveAll() throws Exception;

    void updateById(int idProjectLeaveOrder, LocalDate periodStartDate, LocalDate periodEndDate) throws Exception;

    void deleteById(int idProjectLeaveOrder) throws Exception;
}
