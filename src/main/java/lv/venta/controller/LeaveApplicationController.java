package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.dto.PendingLeaveApprovalDTO;
import lv.venta.model.*;
import lv.venta.repo.*;
import lv.venta.service.IFiltrationService;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequestMapping("/application")
public class LeaveApplicationController {

    @Autowired
    private ILeaveApplicationService leaveApplicationService;

    @Autowired
    private IFiltrationService filtrationService;

    @Autowired
    private ILeaveApplicationRepo leaveApplicationRepo;

    @Autowired
    private ILeaveApplicationApprovalRepo leaveAppApprovalRepo;

    @Autowired
    private ISBLeaveApplicationApprovalRepo sbLeaveApplicationApprovalRepo;

    @Autowired
    private IEmployeeRepo employeeRepo;

    private final String error = "error-page";

    @Autowired
    private IMyUserRepo userRepo;

    private int getLoggedInEmployeeId(Authentication authentication) throws Exception {
        String username = authentication.getName();
        MyUser user = userRepo.findByUsername(username);

        if (user == null || user.getEmployee() == null) {
            throw new Exception("Lietotājam nav piesaistīts darbinieks");
        }

        return user.getEmployee().getIdEmployee();
    }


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

    @GetMapping("/show/all/{id}")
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

//    @GetMapping("/create")
//    public String getControllerCreateLeaveApplication(Model model) {
//        LeaveApplication leaveApplication = new LeaveApplication();
//        model.addAttribute("createLeaveApplication", leaveApplication);
//        return "create-leave-application-page";
//    }
//
//    @PostMapping("/create")
//    public String postControllerCreateLeaveApplication(@Valid LeaveApplication leaveApplication, BindingResult result
//            , Model model) {
//        leaveApplication.setApplicationDate(LocalDate.now());
//        if (result.hasErrors()) {
//            model.addAttribute("createLeaveApplication", leaveApplication);
//            System.out.println(result.getAllErrors());
//            return "create-leave-application-page";
//        } else {
//            try {
//                leaveApplicationService.create(leaveApplication.getLeaveStartDate(),
//                        leaveApplication.getLeaveEndDate(), leaveApplication.getApplicationDate(),
//                        leaveApplication.isApprovedByAll(), leaveApplication.getEmployee(),
//                        leaveApplication.getStatus());
//                return "redirect:/application/show/all";
//            } catch (Exception e) {
//                model.addAttribute("error", e.getMessage());
//                return error;
//            }
//        }
//
//    }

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
    public String getCreateLeaveApplication(Model model, Authentication authentication) throws Exception {

        int idEmployee = getLoggedInEmployeeId(authentication);

        LeaveApplication app = new LeaveApplication();

        Employee emp = employeeRepo.findById(idEmployee).orElseThrow(() -> new Exception("Darbinieks nav atrasts"));

        app.setEmployee(emp);
        app.setStatus(Status.SUBMITTED);

        model.addAttribute("createLeaveApplication", app);
        model.addAttribute("employeeName", filtrationService.retrieveEmployeeNameAndSurnameById(idEmployee));
        model.addAttribute("employeeId", idEmployee);
        model.addAttribute("projects", filtrationService.retrieveAllProjectsByEmployeeId(idEmployee));
        model.addAttribute("scienceBases", filtrationService.retrieveAllScienceBasesByEmployeeId(idEmployee));
        model.addAttribute("totalRemainingDays", filtrationService.retrieveAllRemainingLeaveDaysByEmployee(idEmployee));

        return "create-leave-application-info-page";
    }


    @PostMapping("/info/create")
    public String postCreateLeaveApplicationInfo(@Valid @ModelAttribute("createLeaveApplication") LeaveApplication leaveApplication, BindingResult result, Model model, Authentication authentication) {

        try {
            int employeeId = getLoggedInEmployeeId(authentication);

            leaveApplication.setApplicationDate(LocalDate.now());
            leaveApplication.setStatus(Status.SUBMITTED);

            if (result.hasErrors()) {
                model.addAttribute("employeeName",
                        filtrationService.retrieveEmployeeNameAndSurnameById(employeeId));
                model.addAttribute("employeeId", employeeId);
                model.addAttribute("projects",
                        filtrationService.retrieveAllProjectsByEmployeeId(employeeId));
                model.addAttribute("scienceBases",
                        filtrationService.retrieveAllScienceBasesByEmployeeId(employeeId));
                model.addAttribute("totalRemainingDays",
                        filtrationService.retrieveAllRemainingLeaveDaysByEmployee(employeeId));
                return "create-leave-application-info-page";
            }

            Employee employee = employeeRepo.findById(employeeId).orElseThrow(() -> new Exception("Darbinieks nav " +
                    "atrasts"));

            leaveApplicationService.create(leaveApplication.getLeaveStartDate(), leaveApplication.getLeaveEndDate(),
                    leaveApplication.getApplicationDate(), employee, null);

            return "redirect:/application/show/all";

        } catch (Exception e) {

            if (e.getMessage().contains("Nepieciešama lietotāja izvēle")) {

                model.addAttribute("leaveStartDate", leaveApplication.getLeaveStartDate());
                model.addAttribute("leaveEndDate", leaveApplication.getLeaveEndDate());
                model.addAttribute("employeeId", leaveApplication.getEmployee().getIdEmployee());
                model.addAttribute("applicationDate", leaveApplication.getApplicationDate());
                model.addAttribute("message", e.getMessage());

                return "confirm-moved-working-day-page";
            }

            model.addAttribute("error", e.getMessage());
            return "error-page";
        }
    }


    @PostMapping("/info/create/confirm")
    public String postConfirmMovedWorkingDay(@RequestParam LocalDate leaveStartDate,
                                             @RequestParam LocalDate leaveEndDate,
                                             @RequestParam LocalDate applicationDate, @RequestParam int employeeId,
                                             @RequestParam Boolean workOnMovedWorkingDays, Model model) {
        try {
            Employee employee = employeeRepo.findById(employeeId).orElseThrow(() -> new Exception("Darbinieks nav " +
                    "atrasts"));

            leaveApplicationService.create(leaveStartDate, leaveEndDate, applicationDate, employee,
                    workOnMovedWorkingDays);

            return "redirect:/application/show/all";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/pending")
    public String showPendingApprovals(Model model, Authentication authentication) throws Exception {

        int idApprover = getLoggedInEmployeeId(authentication);

        List<PendingLeaveApprovalDTO> approvals = filtrationService.getPendingApprovalsForApprover(idApprover);

        model.addAttribute("approvals", approvals);

        return "pending-approvals-page";
    }

    @GetMapping("/pending/{id}")
    public String showApprovalForm(@PathVariable int id, Model model, Authentication authentication) throws Exception {

        int idApprover = getLoggedInEmployeeId(authentication);

        List<PendingLeaveApprovalDTO> approvals = filtrationService.getPendingApprovalsForApprover(idApprover);

        PendingLeaveApprovalDTO selected = null;

        for (PendingLeaveApprovalDTO dto : approvals) {
            if (dto.getLeaveApplicationId() == id) {
                selected = dto;
                break;
            }
        }

        if (selected == null) {
            throw new Exception("Iesniegums nav atrasts vai jau apstiprināts");
        }

        model.addAttribute("approval", selected);

        return "approve-leave-application-page";
    }


    @PostMapping("/pending/{id}")
    public String submitApproval(@PathVariable int id, @RequestParam boolean approved,
                                 @RequestParam(required = false) String rejectionReason,
                                 Authentication authentication) throws Exception {

        int idApprover = getLoggedInEmployeeId(authentication);

        leaveApplicationService.approveLeaveApplication(id, idApprover, approved, rejectionReason);

        return "redirect:/application/pending";
    }

}
