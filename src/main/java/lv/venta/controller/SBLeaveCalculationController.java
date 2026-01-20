package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.SBLeaveCalculation;
import lv.venta.service.ISBLeaveCalculationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("sciencebase/calculation")
public class SBLeaveCalculationController {

    private final ISBLeaveCalculationService sbLeaveCalculationService;

    public SBLeaveCalculationController(ISBLeaveCalculationService sbLeaveCalculationService) {
        this.sbLeaveCalculationService = sbLeaveCalculationService;
    }

    private static final String ERROR = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllSBLeaveCalculations(Model model) {
        try {
            List<SBLeaveCalculation> allSBLeaveCalculations = sbLeaveCalculationService.retrieveAll();
            model.addAttribute("allSBLeaveCalculations", allSBLeaveCalculations);
            return "show-all-sb-leave-calculations-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/show/all/{id}")
    public String getControllerShowSBLeaveCalculationsByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            SBLeaveCalculation sbLeaveCalculation = sbLeaveCalculationService.retrieveById(id);
            model.addAttribute("oneSBLeaveCalculation", sbLeaveCalculation);
            return "show-one-sb-leave-calculation-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveSBLeaveCalculation(@PathVariable(name = "id") int id, Model model) {
        try {
            sbLeaveCalculationService.deleteById(id);
            model.addAttribute("allSBLeaveCalculations", sbLeaveCalculationService.retrieveAll());
            return "show-all-sb-leave-calculations-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateSBLeaveCalculation(Model model) {
        SBLeaveCalculation sbLeaveCalculation = new SBLeaveCalculation();
        model.addAttribute("createSBLeaveCalculation", sbLeaveCalculation);
        return "create-sb-leave-calculation-page";
    }

    @PostMapping("/create")
    public String postControllerCreateSBLeaveCalculation(@Valid SBLeaveCalculation sbLeaveCalculation,
                                                         BindingResult result, Model model) {
        if (sbLeaveCalculation == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais atvaļinājuma aprēķins.");
            return ERROR;
        }
        if (result.hasErrors()) {
            model.addAttribute("createSBLeaveCalculation", sbLeaveCalculation);
            System.out.println(result.getAllErrors());
            return "create-sb-leave-calculation-page";
        } else {
            try {
                sbLeaveCalculationService.create(sbLeaveCalculation.getTotalLeaveDays(),
                        sbLeaveCalculation.getRemainingLeaveDays(), sbLeaveCalculation.getScienceBaseElection());
                return "redirect:/sciencebase/calculation/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateSBLeaveCalculationById(@PathVariable(name = "id") int id, Model model) {
        SBLeaveCalculation sbLeaveCalculation;
        try {
            sbLeaveCalculation = sbLeaveCalculationService.retrieveById(id);
            model.addAttribute("updateSBLeaveCalculation", sbLeaveCalculation);
            return "update-sb-leave-calculation-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateSBLeaveCalculationById(@Valid SBLeaveCalculation sbLeaveCalculation,
                                                             BindingResult result, @PathVariable(name = "id") int id,
                                                             Model model) {
        if (sbLeaveCalculation == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais iesnieguma " + "apstiprin" +
                    "ājums.");
            return ERROR;
        }
        if (result.hasErrors()) {
            try {
                SBLeaveCalculation getSBLeaveCalculation = sbLeaveCalculationService.retrieveById(id);
                sbLeaveCalculation.setTotalLeaveDays(getSBLeaveCalculation.getTotalLeaveDays());
                sbLeaveCalculation.setRemainingLeaveDays(getSBLeaveCalculation.getRemainingLeaveDays());

                model.addAttribute("updateSBLeaveCalculation", sbLeaveCalculation);
                return "update-project-leave-calculation-page";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        } else {
            try {
                sbLeaveCalculationService.updateById(id, sbLeaveCalculation.getTotalLeaveDays(),
                        sbLeaveCalculation.getRemainingLeaveDays());
                return "redirect:/sciencebase/calculation/show/" + id;
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }
}
