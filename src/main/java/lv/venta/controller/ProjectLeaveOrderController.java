package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.ProjectLeaveOrder;
import lv.venta.service.IProjectLeaveOrderService;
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
@RequestMapping("project/order")
public class ProjectLeaveOrderController {

    private final IProjectLeaveOrderService projectLeaveOrderService;

    public ProjectLeaveOrderController(IProjectLeaveOrderService projectLeaveOrderService) {
        this.projectLeaveOrderService = projectLeaveOrderService;
    }

    private static final String ERROR = "error-page";

    @GetMapping("/show/all")
    public String getControllerShowAllProjectLeaveOrders(Model model) {
        try {
            List<ProjectLeaveOrder> allProjectLeaveOrders = projectLeaveOrderService.retrieveAll();
            model.addAttribute("allProjectLeaveOrders", allProjectLeaveOrders);
            return "show-all-project-leave-orders-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());

            return ERROR;
        }
    }

    @GetMapping("/show/all/{id}")
    public String getControllerShowProjectLeaveOrderByID(@PathVariable(name = "id") Integer id, Model model) {
        try {
            ProjectLeaveOrder projectLeaveOrder = projectLeaveOrderService.retrieveById(id);
            model.addAttribute("oneProjectLeaveOrder", projectLeaveOrder);
            return "show-one-project-leave-order-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveProjectLeaveOrder(@PathVariable(name = "id") int id, Model model) {
        try {
            projectLeaveOrderService.deleteById(id);
            model.addAttribute("allProjectLeaveOrders", projectLeaveOrderService.retrieveAll());
            return "show-all-project-leave-orders-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @GetMapping("/create")
    public String getControllerCreateProjectLeaveOrder(Model model) {
        ProjectLeaveOrder projectLeaveOrder = new ProjectLeaveOrder();
        model.addAttribute("createProjectLeaveOrder", projectLeaveOrder);
        return "create-project-leave-order-page";
    }

    @PostMapping("/create")
    public String postControllerCreateProjectLeaveOrder(@Valid ProjectLeaveOrder projectLeaveOrder,
                                                        BindingResult result, Model model) {
        projectLeaveOrder.setOrderDate(LocalDate.now());
        if (result.hasErrors()) {
            model.addAttribute("createProjectLeaveOrder", projectLeaveOrder);
            System.out.println(result.getAllErrors());
            return "create-project-leave-order-page";
        } else {
            try {
                projectLeaveOrderService.create(projectLeaveOrder.getOrderNr(), projectLeaveOrder.getOrderDate(),
                        projectLeaveOrder.getLeaveDays(), projectLeaveOrder.getPeriodStartDate(),
                        projectLeaveOrder.getPeriodEndDate(), projectLeaveOrder.getProjectEmployee());
                return "redirect:/project/order/show/all";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }

    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateProjectLeaveOrderById(@PathVariable(name = "id") int id, Model model) {
        ProjectLeaveOrder projectLeaveOrder;
        try {
            projectLeaveOrder = projectLeaveOrderService.retrieveById(id);
            model.addAttribute("updatedProjectLeaveOrder", projectLeaveOrder);
            return "update-project-leave-order-page";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return ERROR;
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateProjectLeaveOrderById(@Valid ProjectLeaveOrder projectLeaveOrder,
                                                           BindingResult result,
                                                           @PathVariable(name = "id") int id, Model model) {
        if (projectLeaveOrder == null) {
            model.addAttribute("error", "Nav iegūts aizpildītais rīkojums.");
            return ERROR;
        }
        if (result.hasErrors()) {
            try {
                System.out.println(result.getAllErrors());
                ProjectLeaveOrder getProjectLeaveOrder = projectLeaveOrderService.retrieveById(id);
                projectLeaveOrder.setOrderNr(getProjectLeaveOrder.getOrderNr());
                projectLeaveOrder.setLeaveDays(getProjectLeaveOrder.getLeaveDays());
                projectLeaveOrder.setOrderDate(getProjectLeaveOrder.getOrderDate());
                projectLeaveOrder.setProjectEmployee(getProjectLeaveOrder.getProjectEmployee());

                model.addAttribute("updatedProjectLeaveOrder", projectLeaveOrder);
                return "update-project-leave-order-page";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        } else {
            try {
                projectLeaveOrderService.updateById(id, projectLeaveOrder.getPeriodStartDate(),
                        projectLeaveOrder.getPeriodEndDate());
                return "redirect:/project/order/show/" + id;
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return ERROR;
            }
        }
    }

}
