package lv.venta.service;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveCalculation;

import java.util.List;

public interface IProjectLeaveCalculationService {
    void create(float totalLeaveDays, float remainingLeaveDays, ProjectEmployee projectEmployee) throws Exception;

    ProjectLeaveCalculation retrieveById(int idProjectLeaveCalculation) throws Exception;

    List<ProjectLeaveCalculation> retrieveAll() throws Exception;

    void updateById(int idProjectLeaveCalculation, float totalLeaveDays, float remainingLeaveDays) throws Exception;

    void deleteById(int idProjectLeaveCalculation) throws Exception;
}
