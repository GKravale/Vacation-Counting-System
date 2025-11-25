package lv.venta.service;

import lv.venta.model.SBLeaveOrder;
import lv.venta.model.ScienceBaseElection;

import java.time.LocalDate;
import java.util.List;

public interface ISBLeaveOrderService {
    void create(int orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate,
                LocalDate periodEndDate, ScienceBaseElection scienceBaseElection) throws Exception;

    //TODO RETRIEVE BY ID
    SBLeaveOrder retrieveById(int idSBLeaveOrder) throws Exception;

    List<SBLeaveOrder> retrieveAll() throws Exception;

    void updateById(int idSBLeaveOrder, LocalDate periodStartDate, LocalDate periodEndDate) throws Exception;

    void deleteById(int idSBLeaveOrder) throws Exception;
}
