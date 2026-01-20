package lv.venta.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lv.venta.model.ScienceBaseElection;
import org.springframework.stereotype.Service;

import lv.venta.model.Employee;
import lv.venta.repo.*;
import lv.venta.service.IEmployeeFilterService;

@Service
public class IEmployeeFilterServiceImpl implements IEmployeeFilterService {

    private final IEmployeeRepo employeeRepo;
    private final IScienceBaseElectionRepo scienceBaseElectionRepo;

    public IEmployeeFilterServiceImpl(
            IEmployeeRepo employeeRepo,
            IScienceBaseElectionRepo scienceBaseElectionRepo) {

        this.employeeRepo = employeeRepo;
        this.scienceBaseElectionRepo = scienceBaseElectionRepo;
    }

	@Override
	public List<Employee> filterBySurname(String surname) {
		return employeeRepo.findBySurnameContainingIgnoreCaseAndDeletedFalse(surname);
	}

	@Override
	public List<Employee> filterByDepartment(String departmentTitle) {
		return employeeRepo.findByDepartment_TitleContainingIgnoreCaseAndDeletedFalse(departmentTitle);
	}

	@Override
	public List<Employee> filterByProject(String projectTitle) {
		return employeeRepo.findByProjectEmployee_Project_TitleContainingIgnoreCaseAndDeletedFalse(projectTitle);
	}

	@Override
	public List<Employee> filterByScienceBase(String positionTitle) {
		return employeeRepo.findByScienceBase_PositionTitleContainingIgnoreCaseAndDeletedFalse(positionTitle);
	}

    @Override
    public List<Employee> getNonElectedEmployeesToday() {

        LocalDate today = LocalDate.now();

        List<ScienceBaseElection> elections = scienceBaseElectionRepo.findByDeletedFalseAndStartDateLessThanEqualAndEndDateGreaterThanEqual(today, today);

        List<Integer> electedEmployeeIds = new ArrayList<>();

        for (ScienceBaseElection e : elections) {
            electedEmployeeIds.add(e.getEmployee().getIdEmployee());
        }

        if (electedEmployeeIds.isEmpty()) {
            return employeeRepo.findByDeletedFalse();
        }

        return employeeRepo.findByIdEmployeeNotInAndDeletedFalse(electedEmployeeIds);
    }


    @Override
    public List<Employee> getElectedEmployeesToday() {

        LocalDate today = LocalDate.now();

        List<ScienceBaseElection> elections = scienceBaseElectionRepo.findByDeletedFalseAndStartDateLessThanEqualAndEndDateGreaterThanEqual(today, today);

        List<Employee> result = new ArrayList<>();

        for (ScienceBaseElection election : elections) {

            Employee employee = election.getEmployee();
            boolean alreadyAdded = false;

            for (Employee existing : result) {
                if (existing.getIdEmployee() == employee.getIdEmployee()) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (!alreadyAdded) {
                result.add(employee);
            }
        }

        return result;
    }


}
