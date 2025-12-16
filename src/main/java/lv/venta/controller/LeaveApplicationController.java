package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.LeaveApplication;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/application")
public class LeaveApplicationController {

    @Autowired
    private ILeaveApplicationService leaveApplicationService;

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
                        leaveApplication.isApprovedByAll(), leaveApplication.getEmployee(), leaveApplication.getStatus());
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
                                                          BindingResult result,
                                                    @PathVariable(name = "id") int id, Model model) {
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
}
