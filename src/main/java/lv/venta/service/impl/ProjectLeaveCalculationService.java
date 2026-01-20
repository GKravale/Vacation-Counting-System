package lv.venta.service.impl;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveCalculation;
import lv.venta.repo.IProjectLeaveCalculationRepo;
import lv.venta.service.IProjectLeaveCalculationService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectLeaveCalculationService implements IProjectLeaveCalculationService {

    private final IProjectLeaveCalculationRepo projectLeaveCalculationRepo;


    public ProjectLeaveCalculationService(
            IProjectLeaveCalculationRepo projectLeaveCalculationRepo) {

        this.projectLeaveCalculationRepo = projectLeaveCalculationRepo;
    }

	@Override
	public void create(float totalLeaveDays, float remainingLeaveDays, ProjectEmployee projectEmployee)
			throws Exception {
		if (totalLeaveDays < 0 || remainingLeaveDays < 0 || projectEmployee == null
				|| remainingLeaveDays > totalLeaveDays) {
			throw new Exception("Ievades parametri ir nepareizi.");
		}
		if (!projectLeaveCalculationRepo.existsByProjectEmployee(projectEmployee)) {
			ProjectLeaveCalculation newPLCalculation = new ProjectLeaveCalculation(totalLeaveDays, remainingLeaveDays,
					projectEmployee, false);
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

		ProjectLeaveCalculation pLC = projectLeaveCalculationRepo.findById(idProjectLeaveCalculation).get();

		if (pLC.isDeleted()) {
			throw new Exception("Project Leave Calculation with given id has been deleted");
		}

		ProjectEmployee projEmp = pLC.getProjectEmployee();
		if (projEmp != null && projEmp.isDeleted()) {
			ProjectEmployee fakeProjEmp = new ProjectEmployee();
			fakeProjEmp.setIdProjectEmployee(0);
			pLC.setProjectEmployee(fakeProjEmp);
		}

		return pLC;
	}

	@Override
	public List<ProjectLeaveCalculation> retrieveAll() throws Exception {
		ArrayList<ProjectLeaveCalculation> projLeaveCalc = new ArrayList<>(
				projectLeaveCalculationRepo.findByDeletedFalse());
		if (projLeaveCalc.isEmpty()) {
			throw new Exception("Datubāzē nav neviena atvaļinājuma aprēķina.");
		}

		for (ProjectLeaveCalculation pLC : projLeaveCalc) {
			ProjectEmployee projEmp = pLC.getProjectEmployee();
			if (projEmp != null && projEmp.isDeleted()) {
				ProjectEmployee fakeProjEmp = new ProjectEmployee();
				fakeProjEmp.setIdProjectEmployee(0);
				pLC.setProjectEmployee(fakeProjEmp);
			}
		}
		return projLeaveCalc;
	}

	@Override
	public void updateById(int idProjectLeaveCalculation, float totalLeaveDays, float remainingLeaveDays)
			throws Exception {
		ProjectLeaveCalculation projectLeaveCalculation = retrieveById(idProjectLeaveCalculation);

		projectLeaveCalculation.setTotalLeaveDays(totalLeaveDays);
		projectLeaveCalculation.setRemainingLeaveDays(remainingLeaveDays);

		projectLeaveCalculationRepo.save(projectLeaveCalculation);
	}

	@Override
	public void deleteById(int idProjectLeaveCalculation) throws Exception {

		if (idProjectLeaveCalculation < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		ProjectLeaveCalculation projectLeaveCalculation = retrieveById(idProjectLeaveCalculation);
		
		projectLeaveCalculation.setDeleted(true);
		
		projectLeaveCalculationRepo.save(projectLeaveCalculation);
	}

}
