package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.*;
import lv.venta.service.IFiltrationService;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.List;

@Controller
@RequestMapping("/application")
public class LeaveApplicationController {

    @Autowired
    private ILeaveApplicationService leaveApplicationService;

    @Autowired
    private IFiltrationService filtrationService;

    private final String error = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllLeaveApplications(Model model) {
        try {
            List<LeaveApplication> allLeaveApplications = leaveApplicationService.retrieveAll();
            model.addAttribute("allLeaveApplications", allLeaveApplications);
            return "show-all-leave-applications-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());

            return error;
        }
    }

    @GetMapping("/show/{id}")
    public String getControllerShowLeaveApplicationByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            LeaveApplication leaveApplication = leaveApplicationService.retrieveById(id);
            model.addAttribute("oneLeaveApplication", leaveApplication);
            return "show-one-leave-application-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveLeaveApplication(@PathVariable(name = "id") int id, Model model) {
        try {
            leaveApplicationService.deleteById(id);
            model.addAttribute("allLeaveApplications", leaveApplicationService.retrieveAll());
            return "show-all-leave-applications-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateLeaveApplication(Model model) {
        LeaveApplication leaveApplication = new LeaveApplication();
        model.addAttribute("createLeaveApplication", leaveApplication);
        return "create-leave-application-page";
    }

    @PostMapping("/create")
    public String postControllerCreateLeaveApplication(@Valid LeaveApplication leaveApplication, BindingResult result
            , Model model) {
        leaveApplication.setApplicationDate(LocalDate.now());
        if (result.hasErrors()) {
            model.addAttribute("createLeaveApplication", leaveApplication);
            System.out.println(result.getAllErrors());
            return "create-leave-application-page";
        } else {
            try {
                leaveApplicationService.create(leaveApplication.getLeaveStartDate(),
                        leaveApplication.getLeaveEndDate(), leaveApplication.getApplicationDate(),
                        leaveApplication.isApprovedByAll(), leaveApplication.getEmployee(),
                        leaveApplication.getStatus());
                return "redirect:/application/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return error;
            }
        }

    }


    @GetMapping("/update/{id}")
    public String getControllerUpdateLeaveApplicationById(@PathVariable(name = "id") int id, Model model) {
        LeaveApplication leaveApplication;
        try {
            leaveApplication = leaveApplicationService.retrieveById(id);
            model.addAttribute("leaveApplication", leaveApplication);
            return "update-leave-application-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateLeaveApplicationById(@Valid LeaveApplication leaveApplication,
                                                           BindingResult result, @PathVariable(name = "id") int id,
                                                           Model model) {
        if (leaveApplication == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais iesniegums.");
            return error;
        }
        if (result.hasErrors()) {
            try {
                LeaveApplication getleaveApplication = leaveApplicationService.retrieveById(id);
                leaveApplication.setLeaveStartDate(getleaveApplication.getLeaveStartDate());
                leaveApplication.setLeaveEndDate(getleaveApplication.getLeaveEndDate());
                leaveApplication.setApplicationDate(getleaveApplication.getApplicationDate());

                model.addAttribute("leaveApplication", leaveApplication);
                return "update-leave-application-page";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return error;
            }
        } else {
            try {
                leaveApplicationService.updateById(id, leaveApplication.getLeaveStartDate(),
                        leaveApplication.getLeaveEndDate());
                return "redirect:/application/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return error;
            }
        }
    }

    @GetMapping("/info/create")
    public String getCreateLeaveApplication(Model model) throws Exception {

        int idEmployee = 1;

        LeaveApplication app = new LeaveApplication();
        Employee emp = new Employee();
        emp.setIdEmployee(idEmployee);
        app.setEmployee(emp);
        app.setStatus(Status.SUBMITTED);

        model.addAttribute("createLeaveApplication", app);
        model.addAttribute("employeeName", filtrationService.retrieveEmployeeNameAndSurnameById(idEmployee));
        model.addAttribute("employeeId", idEmployee);
        model.addAttribute("projects", filtrationService.retrieveAllProjectsByEmployeeId(idEmployee));
        model.addAttribute("scienceBases", filtrationService.retrieveAllScienceBasesByEmployeeId(idEmployee));

        return "create-leave-application-info-page";
    }

    @PostMapping("/info/create")
    public String postCreateLeaveApplicationInfo(@Valid @ModelAttribute("createLeaveApplication") LeaveApplication leaveApplication,
                                                 BindingResult result, String sourceType, int sourceId, Model model) throws Exception {
        try {
            int employeeId = leaveApplication.getEmployee().getIdEmployee();
            leaveApplication.setApplicationDate(LocalDate.now());
            leaveApplication.setStatus(Status.SUBMITTED);

            if (result.hasErrors()) {
                System.out.println(result.getAllErrors());

                model.addAttribute("employeeName", filtrationService.retrieveEmployeeNameAndSurnameById(employeeId));
                model.addAttribute("employeeId", employeeId);
                model.addAttribute("projects", filtrationService.retrieveAllProjectsByEmployeeId(employeeId));
                model.addAttribute("scienceBases", filtrationService.retrieveAllScienceBasesByEmployeeId(employeeId));

                return "create-leave-application-info-page";
            }

            long requestedDays = leaveApplication.getLeaveStartDate().until(leaveApplication.getLeaveEndDate(),
                    ChronoUnit.DAYS) + 1;

            if (requestedDays <= 0) {
                throw new Exception("Beigu datums nevar būt agrāks par sākuma datumu.");
            }

            float allowedDays;

            if (sourceType.equals("PROJECT")) {
                allowedDays = filtrationService.retrieveRemainingLeaveDaysByEmployeeAndProject(employeeId, sourceId);
            } else {
                allowedDays = filtrationService.retrieveRemainingLeaveDaysByEmployeeAndScienceBase(employeeId,
                        sourceId);
            }

            if (requestedDays > allowedDays) {
                throw new Exception("Pieprasīts (" + requestedDays + ") dienas, bet pieejamas tikai (" + allowedDays + ") dienas.");
            }

            leaveApplicationService.create(leaveApplication.getLeaveStartDate(), leaveApplication.getLeaveEndDate(),
                    leaveApplication.getApplicationDate(), leaveApplication.isApprovedByAll(),
                    leaveApplication.getEmployee(), leaveApplication.getStatus());

            return "redirect:/application/show/all";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "error-page";
        }
    }


}
