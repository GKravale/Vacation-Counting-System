package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.LeaveApplicationApproval;
import lv.venta.model.ProjectEmployee;
import lv.venta.service.ILeaveAppApprovalService;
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
@RequestMapping("/application/approval")
public class LeaveAppApprovalController {

    //TODO nevajadzigs kontrolieris? ja nu vienigi prieks admin

    @Autowired
    private ILeaveAppApprovalService leaveAppApprovalService;

    private final String error = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllLeaveAppApprovals(Model model) {
        try {
            List<LeaveApplicationApproval> allLeaveAppApprovals = leaveAppApprovalService.retrieveAll();
            model.addAttribute("allLeaveAppApprovals", allLeaveAppApprovals);
            return "show-all-leave-app-approvals-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @GetMapping("/show/all/{id}")
    public String getControllerShowLeaveAppApprovalsByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            LeaveApplicationApproval leaveApplicationApproval = leaveAppApprovalService.retrieveById(id);
            model.addAttribute("oneLeaveAppApproval", leaveApplicationApproval);
            return "show-one-leave-app-approval-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveLeaveAppApproval(@PathVariable(name = "id") int id, Model model) {
        try {
            leaveAppApprovalService.deleteById(id);
            model.addAttribute("allLeaveAppApprovals", leaveAppApprovalService.retrieveAll());
            return "show-all-leave-app-approvals-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateLeaveAppApproval(Model model) {
        LeaveApplicationApproval leaveApplicationApproval = new LeaveApplicationApproval();
        model.addAttribute("createLeaveAppApproval", leaveApplicationApproval);
        return "create-leave-app-approval-page";
    }

    @PostMapping("/create")
    public String postControllerCreateLeaveAppApproval(@Valid LeaveApplicationApproval leaveApplicationApproval,
                                                       BindingResult result, Model model) {
        leaveApplicationApproval.setApprovalDate(LocalDate.now());
        if (result.hasErrors()) {
            model.addAttribute("createLeaveAppApproval", leaveApplicationApproval);
            System.out.println(result.getAllErrors());
            return "create-leave-app-approval-page";
        } else {
            try {
                leaveAppApprovalService.create(leaveApplicationApproval.getApprovalDate(),
                        leaveApplicationApproval.isApproved(), leaveApplicationApproval.getApprover(),
                        leaveApplicationApproval.getLeaveApplication(), leaveApplicationApproval.getProjectEmployee());
                return "redirect:/application/approval/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return error;
            }
        }

    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateLeaveAppApprovalById(@PathVariable(name = "id") int id, Model model) {
        LeaveApplicationApproval leaveApplicationApproval;
        try {
            leaveApplicationApproval = leaveAppApprovalService.retrieveById(id);
            model.addAttribute("updatedLeaveApplicationApproval", leaveApplicationApproval);
            return "update-leave-app-approval-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return error;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateLeaveAppApprovalById(@Valid LeaveApplicationApproval leaveApplicationApproval,
                                                           BindingResult result, @PathVariable(name = "id") int id,
                                                           Model model) {
        if (leaveApplicationApproval == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais iesnieguma apstiprinājums.");
            return error;
        }
        if (result.hasErrors()) {
            try {
                LeaveApplicationApproval getLeaveAppApproval = leaveAppApprovalService.retrieveById(id);
                leaveApplicationApproval.setApproved(getLeaveAppApproval.isApproved());
                leaveApplicationApproval.setApprover(getLeaveAppApproval.getApprover());

                model.addAttribute("updatedLeaveAppApproval", leaveApplicationApproval);
                return "update-leave-app-approval-page";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return error;
            }
        } else {
            try {
                leaveAppApprovalService.updateById(id, leaveApplicationApproval.isApproved(),
                        leaveApplicationApproval.getApprover());
                return "redirect:/application/approval/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return error;
            }
        }
    }
}
