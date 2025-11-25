package lv.venta.service;

import lv.venta.model.SBLeaveCalculation;
import lv.venta.model.ScienceBaseElection;

import java.util.List;

public interface ISBLeaveCalculationService {

    //TODO CREATE
    void create(float totalLeaveDays, float remainingLeaveDays, ScienceBaseElection scienceBaseElection) throws Exception;

    SBLeaveCalculation retrieveById(int idSBLeaveCalculation) throws Exception;

    List<SBLeaveCalculation> retrieveAll() throws Exception;

    void deleteById(int idSBLeaveCalculation) throws Exception;
}
