package lv.venta.service.impl;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveOrder;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.repo.IProjectLeaveOrderRepo;
import lv.venta.service.IProjectLeaveOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectLeaveOrderService implements IProjectLeaveOrderService {

    @Autowired
    private IProjectLeaveOrderRepo projectLeaveOrderRepo;

    @Autowired
    private IProjectEmployeeRepo projectEmployeeRepo;

    @Override
    public void create(String orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate,
                       LocalDate periodEndDate, ProjectEmployee projectEmployee) throws Exception {

        //TODO leaveDays nevajadzētu aprēķināt pēc datumiem un manuāli nemaz nevajadzētu ievadīt
        // aprekinat starpibu, ja pietiek laiks, aprekinat pec gramatveza kalendara
        if (orderDate == null || periodStartDate == null || periodEndDate == null || projectEmployee == null || orderNr == null || leaveDays < 3) {
            throw new Exception("Ievades parametri nav pareizi vai tie nevar būt tukši.");
        }

        if (!projectLeaveOrderRepo.existsByOrderNr(orderNr)) {
            ProjectLeaveOrder newProjectLeaveOrder = new ProjectLeaveOrder(orderNr, orderDate, leaveDays,
                    periodStartDate, periodEndDate, projectEmployee, false);
            projectLeaveOrderRepo.save(newProjectLeaveOrder);
        } else {
            throw new Exception("Rīkojums ar Nr: (" + orderNr + ") jau eksistē.");
        }
    }

    @Override
    public ProjectLeaveOrder retrieveById(int idProjectLeaveOrder) throws Exception {

        if (idProjectLeaveOrder < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }
        
        ProjectLeaveOrder pLO = projectLeaveOrderRepo.findById(idProjectLeaveOrder).get();
        
        if (pLO.isDeleted()) {
			throw new Exception("Project Leave Order with given id has been deleted");
		}

		ProjectEmployee projEmp = pLO.getProjectEmployee();
		if (projEmp != null && projEmp.isDeleted()) {
			ProjectEmployee fakeProjEmp = new ProjectEmployee();
			fakeProjEmp.setIdProjectEmployee(0);
			pLO.setProjectEmployee(fakeProjEmp);
		}

		return pLO;
    }

    @Override
    public List<ProjectLeaveOrder> retrieveAll() throws Exception {
        
    	ArrayList<ProjectLeaveOrder> projectLeaveOrders = new ArrayList<>(projectLeaveOrderRepo.findByDeletedFalse());
    	if (projectLeaveOrders.isEmpty()) {
            throw new Exception("Datubāzē nav neviena rīkojuma.");
        }
    	
    	for (ProjectLeaveOrder pLO : projectLeaveOrders) {
			ProjectEmployee projEmp = pLO.getProjectEmployee();
			if (projEmp != null && projEmp.isDeleted()) {
				ProjectEmployee fakeProjEmp = new ProjectEmployee();
				fakeProjEmp.setIdProjectEmployee(0);
				pLO.setProjectEmployee(fakeProjEmp);
			}
		}
    	
        return projectLeaveOrders;
    }

    @Override
    public void updateById(int idProjectLeaveOrder, LocalDate periodStartDate, LocalDate periodEndDate) throws Exception {

        ProjectLeaveOrder projectLeaveOrder = retrieveById(idProjectLeaveOrder);

        projectLeaveOrder.setPeriodStartDate(periodStartDate);
        projectLeaveOrder.setPeriodEndDate(periodEndDate);
        projectLeaveOrder.setOrderDate(LocalDate.now());

        projectLeaveOrderRepo.save(projectLeaveOrder);

    }

    @Override
    public void deleteById(int idProjectLeaveOrder) throws Exception {

        if (idProjectLeaveOrder < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        ProjectLeaveOrder projectLeaveOrder = retrieveById(idProjectLeaveOrder);

        projectLeaveOrder.setDeleted(true);

        projectLeaveOrderRepo.save(projectLeaveOrder);
    }

}
