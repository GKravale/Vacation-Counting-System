package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.ProjectLeaveCalculation;
import lv.venta.service.IProjectLeaveCalculationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("project/calculation")
public class ProjectLeaveCalculationController {

    private final IProjectLeaveCalculationService projectLeaveCalculationService;

    public ProjectLeaveCalculationController(IProjectLeaveCalculationService projectLeaveCalculationService) {
        this.projectLeaveCalculationService = projectLeaveCalculationService;
    }

    private static final String ERROR = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllProjectLeaveCalculations(Model model) {
        try {
            List<ProjectLeaveCalculation> allProjectLeaveCalculations = projectLeaveCalculationService.retrieveAll();
            model.addAttribute("allProjectLeaveCalculations", allProjectLeaveCalculations);
            return "show-all-project-leave-calculations-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/show/all/{id}")
    public String getControllerShowProjectLeaveCalculationsByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            ProjectLeaveCalculation projectLeaveCalculation = projectLeaveCalculationService.retrieveById(id);
            model.addAttribute("oneProjectLeaveCalculation", projectLeaveCalculation);
            return "show-one-project-leave-calculation-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveProjectLeaveCalculation(@PathVariable(name = "id") int id, Model model) {
        try {
            projectLeaveCalculationService.deleteById(id);
            model.addAttribute("allProjectLeaveCalculations", projectLeaveCalculationService.retrieveAll());
            return "show-all-project-leave-calculations-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateProjectLeaveCalculation(Model model) {
        ProjectLeaveCalculation projectLeaveCalculation = new ProjectLeaveCalculation();
        model.addAttribute("createProjectLeaveCalculation", projectLeaveCalculation);
        return "create-project-leave-calculation-page";
    }

    @PostMapping("/create")
    public String postControllerCreateProjectLeaveCalculation(@Valid ProjectLeaveCalculation projectLeaveCalculation,
                                                              BindingResult result, Model model) {
        if (projectLeaveCalculation == null) {
            model.addAttribute("error",
                    "Nav iegūts aizpildītais atvaļinājuma " + "apr" + "ēķins" + ".");
            return ERROR;
        }
        if (result.hasErrors()) {
            System.out.println(result.getAllErrors());
            return "create-project-leave-calculation-page";
        } else {
            try {
                projectLeaveCalculationService.create(projectLeaveCalculation.getTotalLeaveDays(),
                        projectLeaveCalculation.getRemainingLeaveDays(), projectLeaveCalculation.getProjectEmployee());
                return "redirect:/project/calculation/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateProjectLeaveCalculationById(@PathVariable(name = "id") int id, Model model) {
        ProjectLeaveCalculation projectLeaveCalculation;
        try {
            projectLeaveCalculation = projectLeaveCalculationService.retrieveById(id);
            model.addAttribute("updatedProjectLeaveCalculation", projectLeaveCalculation);
            return "update-project-leave-calculation-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateProjectLeaveCalculationById(@Valid ProjectLeaveCalculation projectLeaveCalculation, BindingResult result, @PathVariable(name = "id") int id, Model model) {
        if (projectLeaveCalculation == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais iesnieguma " +
                    "apstiprinājums.");
            return ERROR;
        }
        if (result.hasErrors()) {
            try {
                ProjectLeaveCalculation getProjectLeaveCalculation = projectLeaveCalculationService.retrieveById(id);
                projectLeaveCalculation.setTotalLeaveDays(getProjectLeaveCalculation.getTotalLeaveDays());
                projectLeaveCalculation.setRemainingLeaveDays(getProjectLeaveCalculation.getRemainingLeaveDays());

                model.addAttribute("updatedProjectLeaveCalculation", projectLeaveCalculation);
                return "update-project-leave-calculation-page";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        } else {
            try {
                projectLeaveCalculationService.updateById(id, projectLeaveCalculation.getTotalLeaveDays(),
                        projectLeaveCalculation.getRemainingLeaveDays());
                return "redirect:/project/calculation/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }

}


