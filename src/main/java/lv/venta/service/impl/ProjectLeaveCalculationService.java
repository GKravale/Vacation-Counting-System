package lv.venta.service.impl;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveCalculation;
import lv.venta.repo.IProjectEmployee;
import lv.venta.repo.IProjectLeaveCalculationRepo;
import lv.venta.service.IProjectLeaveCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectLeaveCalculationService implements IProjectLeaveCalculationService {

    @Autowired
    private IProjectLeaveCalculationRepo projectLeaveCalculationRepo;

    @Autowired
    private IProjectEmployee projectEmployeeRepo;

    @Override
    public void create(float totalLeaveDays, float remainingLeaveDays, ProjectEmployee projectEmployee) throws Exception {
        if (totalLeaveDays < 0 || remainingLeaveDays < 0 || projectEmployee == null || remainingLeaveDays > totalLeaveDays) {
            throw new Exception("Ievades parametri ir nepareizi.");
        }
        if (!projectLeaveCalculationRepo.existsByProjectEmployee(projectEmployee)) {
            ProjectLeaveCalculation newPLCalculation = new ProjectLeaveCalculation(totalLeaveDays, remainingLeaveDays
                    , projectEmployee);
            projectLeaveCalculationRepo.save(newPLCalculation);
        } else {
            throw new Exception("Atvaļinājuma aprēķins projekta darbiniekam " + projectEmployee + " jau eksistē.");
        }
    }

    @Override
    public ProjectLeaveCalculation retrieveById(int idProjectLeaveCalculation) throws Exception {
        if (idProjectLeaveCalculation < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        return projectLeaveCalculationRepo.findById(idProjectLeaveCalculation).orElseThrow(() -> new Exception("Atva" + "ļinājuma aprēķins ar ID: " + idProjectLeaveCalculation + " neeksistē"));
    }

    @Override
    public List<ProjectLeaveCalculation> retrieveAll() throws Exception {
        if (projectLeaveCalculationRepo.count() == 0) {
            throw new Exception("Datubāzē nav neviena atvaļinājuma aprēķina.");
        }
        return projectLeaveCalculationRepo.findAll();
    }

    //UPDATE pagaidām nav ko updeitot, jo nevajadzētu, lai lietotājs manuāli varētu mainīt

    @Override
    public void deleteById(int idProjectLeaveCalculation) throws Exception {

        if (idProjectLeaveCalculation < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        ProjectLeaveCalculation projectLeaveCalculation = retrieveById(idProjectLeaveCalculation);

        //TODO var

        //        ProjectEmployee projectEmployee = projectLeaveCalculation.getProjectEmployee();
        //
        //        if (projectEmployee != null && projectEmployeeRepo.existsById(projectEmployee.getIdProjectEmployee
        //        ())) {
        //            throw new Exception("Atvaļinājuma aprēķinu nevar dzēst, jo tas ir piesaistīts esošam projekta
        //            darbiniekam."
        //            );
        //        }

        projectLeaveCalculationRepo.delete(projectLeaveCalculation);
    }

}
