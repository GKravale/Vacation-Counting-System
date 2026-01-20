package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.SBLeaveOrder;
import lv.venta.service.ISBLeaveOrderService;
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
@RequestMapping("sciencebase/order")
public class SBLeaveOrderController {

    private final ISBLeaveOrderService sbLeaveOrderService;

    public SBLeaveOrderController(ISBLeaveOrderService sbLeaveOrderService) {
        this.sbLeaveOrderService = sbLeaveOrderService;
    }

    private static final String ERROR = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllSBLeaveOrders(Model model) {
        try {
            List<SBLeaveOrder> allSBLeaveOrders = sbLeaveOrderService.retrieveAll();
            model.addAttribute("allSBLeaveOrders", allSBLeaveOrders);
            return "show-all-sb-leave-orders-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());

            return ERROR;
        }
    }

    @GetMapping("/show/all/{id}")
    public String getControllerShowBSLeaveOrderByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            SBLeaveOrder sbLeaveOrder = sbLeaveOrderService.retrieveById(id);
            model.addAttribute("oneSBLeaveOrder", sbLeaveOrder);
            return "show-one-sb-leave-order-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveSBLeaveOrder(@PathVariable(name = "id") int id, Model model) {
        try {
            sbLeaveOrderService.deleteById(id);
            model.addAttribute("allSBLeaveOrders", sbLeaveOrderService.retrieveAll());
            return "show-all-sb-leave-orders-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateSBLeaveOrder(Model model) {
        SBLeaveOrder sbLeaveOrder = new SBLeaveOrder();
        model.addAttribute("createSBLeaveOrder", sbLeaveOrder);
        return "create-sb-leave-order-page";
    }

    @PostMapping("/create")
    public String postControllerCreateSBLeaveOrder(@Valid SBLeaveOrder sbLeaveOrder,
                                                        BindingResult result, Model model) {
        sbLeaveOrder.setOrderDate(LocalDate.now());
        if (result.hasErrors()) {
            model.addAttribute("createSBProjectLeaveOrder", sbLeaveOrder);
            System.out.println(result.getAllErrors());
            return "create-sb-leave-order-page";
        } else {
            try {
                sbLeaveOrderService.create(sbLeaveOrder.getOrderNr(), sbLeaveOrder.getOrderDate(),
                        sbLeaveOrder.getLeaveDays(), sbLeaveOrder.getPeriodStartDate(),
                        sbLeaveOrder.getPeriodEndDate(), sbLeaveOrder.getScienceBaseElection());
                return "redirect:/sciencebase/order/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateSBLeaveOrderById(@PathVariable(name = "id") int id, Model model) {
        SBLeaveOrder sbLeaveOrder;
        try {
            sbLeaveOrder = sbLeaveOrderService.retrieveById(id);
            model.addAttribute("updatedSBLeaveOrder", sbLeaveOrder);
            return "update-sb-leave-order-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateSLeaveOrderById(@Valid SBLeaveOrder sbLeaveOrder,
                                                            BindingResult result,
                                                            @PathVariable(name = "id") int id, Model model) {
        if (sbLeaveOrder == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais rīkojums.");
            return ERROR;
        }
        if (result.hasErrors()) {
            try {
                System.out.println(result.getAllErrors());
                SBLeaveOrder getSBLeaveOrder = sbLeaveOrderService.retrieveById(id);
                sbLeaveOrder.setPeriodStartDate(getSBLeaveOrder.getPeriodStartDate());
                sbLeaveOrder.setPeriodEndDate(getSBLeaveOrder.getPeriodEndDate());

                model.addAttribute("updatedSBLeaveOrder", sbLeaveOrder);
                return "update-sb-leave-order-page";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        } else {
            try {
                sbLeaveOrderService.updateById(id, sbLeaveOrder.getPeriodStartDate(),
                        sbLeaveOrder.getPeriodEndDate());
                return "redirect:/sciencebase/order/show/" + id;
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }

}
