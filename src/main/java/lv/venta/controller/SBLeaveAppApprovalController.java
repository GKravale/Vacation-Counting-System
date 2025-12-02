package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.LeaveApplicationApproval;
import lv.venta.model.SBLeaveApplicationApproval;
import lv.venta.service.ISBLeaveAppApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("sciencebase/application/approval")
public class SBLeaveAppApprovalController {

    @Autowired
    private ISBLeaveAppApprovalService sBLeaveAppApprovalService;

    private final String error = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllSBLeaveAppApprovals(Model model) {
        try {
            List<SBLeaveApplicationApproval> allSBLeaveAppApprovals = sBLeaveAppApprovalService.retrieveAll();
            model.addAttribute("allSBLeaveAppApprovals", allSBLeaveAppApprovals);
            return "show-all-sb-leave-app-approvals-page";
        } catch (Exception e) {
            model.addAttribute("showAllError", e.getMessage());
            return error;
        }
    }

    @GetMapping("/show/{id}")
    public String getControllerShowSBLeaveAppApprovalsByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            SBLeaveApplicationApproval sBLeaveApplicationApproval = sBLeaveAppApprovalService.retrieveById(id);
            model.addAttribute("oneSBLeaveAppApproval", sBLeaveApplicationApproval);
            return "show-one-sb-leave-app-approval-page";
        } catch (Exception e) {
            model.addAttribute("showOneError", e.getMessage());
            return error;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveSBLeaveAppApproval(@PathVariable(name = "id") int id, Model model) {
        try {
            sBLeaveAppApprovalService.deleteById(id);
            model.addAttribute("allSBLeaveAppApprovals", sBLeaveAppApprovalService.retrieveAll());
            return "show-all-sb-leave-app-approvals-page";
        } catch (Exception e) {
            model.addAttribute("deleteError", e.getMessage());
            return error;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateSBLeaveAppApproval(Model model) {
        SBLeaveApplicationApproval sBLeaveApplicationApproval = new SBLeaveApplicationApproval();
        model.addAttribute("createSBLeaveAppApproval", sBLeaveApplicationApproval);
        return "create-sb-leave-app-approval-page";
    }

    @PostMapping("/create")
    public String postControllerCreateSBLeaveAppApproval(@Valid SBLeaveApplicationApproval sBLeaveApplicationApproval
            , BindingResult result, Model model) {
        if (sBLeaveApplicationApproval == null) {
            model.addAttribute("createSBLeaveAppApprovalError", "Nav iegūts aizpildītais iesnieguma apstiprinājums.");
            return error;
        }
        if (result.hasErrors()) {
            return "create-sb-leave-app-approval-page";
        } else {
            try {
                sBLeaveAppApprovalService.create(sBLeaveApplicationApproval.getApprovalDate(),
                        sBLeaveApplicationApproval.isApproved(), sBLeaveApplicationApproval.getApprover(),
                        sBLeaveApplicationApproval.getLeaveApplication(),
                        sBLeaveApplicationApproval.getScienceBaseElection());
                return "redirect:sciencebase/application/approval/show/all";
            } catch (Exception e) {
                model.addAttribute("createLeaveAppApprovalError", e.getMessage());
                return error;
            }
        }

    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateSBLeaveAppApprovalById(@PathVariable(name = "id") int id, Model model) {
        SBLeaveApplicationApproval sBLeaveApplicationApproval;
        try {
            sBLeaveApplicationApproval = sBLeaveAppApprovalService.retrieveById(id);
            model.addAttribute("updatedSBLeaveApplicationApproval", sBLeaveApplicationApproval);
            return "update-sb-leave-app-approval-page";
        } catch (Exception e) {
            model.addAttribute("updatedSBLeaveAppApprovalError", e.getMessage());
            return error;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateSBLeaveAppApprovalById(@Valid SBLeaveApplicationApproval sBLeaveApplicationApproval, BindingResult result, @PathVariable(name = "id") int id, Model model) {
        if (sBLeaveApplicationApproval == null) {
            model.addAttribute("updatedSBLeaveAppApprovalError", "Nav iegūts aizpildītais iesnieguma apstiprinājums.");
            return error;
        }
        if (result.hasErrors()) {
            try {
                SBLeaveApplicationApproval getLeaveAppApproval = sBLeaveAppApprovalService.retrieveById(id);
                sBLeaveApplicationApproval.setApproved(getLeaveAppApproval.isApproved());
                sBLeaveApplicationApproval.setApprover(getLeaveAppApproval.getApprover());

                model.addAttribute("updatedLeaveAppApproval", sBLeaveApplicationApproval);
                return "update-leave-app-approval-page";
            } catch (Exception e) {
                model.addAttribute("updatedLeaveAppApprovalError", e.getMessage());
                return error;
            }
        } else {
            try {
                sBLeaveAppApprovalService.updateById(id, sBLeaveApplicationApproval.isApproved(),
                        sBLeaveApplicationApproval.getApprover());
                return "redirect:/sciencebase/application/approval/show/" + id;
            } catch (Exception e) {
                model.addAttribute("updateLeaveApplicationError", e.getMessage());
                return error;
            }
        }
    }
}
