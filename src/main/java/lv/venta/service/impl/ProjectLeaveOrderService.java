package lv.venta.service.impl;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveOrder;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.repo.IProjectLeaveOrderRepo;
import lv.venta.service.IProjectLeaveOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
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

        return projectLeaveOrderRepo.findById(idProjectLeaveOrder).orElseThrow(() -> new Exception("Rīkojums ar ID: " + idProjectLeaveOrder + " neeksistē"));
    }

    @Override
    public List<ProjectLeaveOrder> retrieveAll() throws Exception {
        if (projectLeaveOrderRepo.count() == 0) {
            throw new Exception("Datubāzē nav neviena rīkojuma.");
        }
        return projectLeaveOrderRepo.findAll();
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

        ProjectEmployee projectEmployee = projectLeaveOrder.getProjectEmployee();

        if (projectEmployee != null && projectEmployeeRepo.existsById(projectEmployee.getIdProjectEmployee())) {
            throw new Exception("Atvaļinājuma rīkojumu nevar dzēst, jo tas ir piesaistīts esošam projekta " +
                    "darbiniekam" + ".");
        }

        projectLeaveOrderRepo.delete(projectLeaveOrder);
    }

}
