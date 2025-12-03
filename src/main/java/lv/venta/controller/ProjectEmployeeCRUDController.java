package lv.venta.controller;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;
import lv.venta.model.Employee;
import lv.venta.model.Project;
import lv.venta.model.ProjectEmployee;
import lv.venta.service.ICRUDEmployeeService;
import lv.venta.service.ICRUDProjectEmployeeService;
import lv.venta.service.ICRUDProjectService;

@Controller
@RequestMapping("/projectEmployee/CRUD") // localhost:8081/projectemployee/CRUD
public class ProjectEmployeeCRUDController {

    @Autowired
    private ICRUDProjectEmployeeService projectEmployeeService;

    @Autowired
    private ICRUDEmployeeService employeeService;

    @Autowired
    private ICRUDProjectService projectService;

    @GetMapping("/create")
    public String getControllerCreateProjectEmployee(Model model) {
        model.addAttribute("projectEmployee", new ProjectEmployee());
        try {
            model.addAttribute("employees", employeeService.retrieveAll());
            model.addAttribute("projects", projectService.retrieveAll());
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
        return "create-project-employee-page";
    }

    @PostMapping("/create")
    public String postControllerCreateProjectEmployee(
            @Valid ProjectEmployee projectEmployee,
            BindingResult result,
            Model model) {

        if (projectEmployee == null) {
            model.addAttribute("package", "The ProjectEmployee object is not provided");
            return "show-error-page";
        }

        if (result.hasErrors()) {
            try {
                model.addAttribute("employees", employeeService.retrieveAll());
                model.addAttribute("projects", projectService.retrieveAll());
            } catch (Exception e) {
                model.addAttribute("package", e.getMessage());
                return "show-error-page";
            }
            return "create-project-employee-page";
        }

        try {
            projectEmployeeService.create(
                    projectEmployee.getPosition(),
                    projectEmployee.getStartDate(),
                    projectEmployee.getEndDate(),
                    projectEmployee.getEmployee(),
                    projectEmployee.getProject()
            );
            return "redirect:/projectEmployee/CRUD/all";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/all")
    public String getControllerGetAllProjectEmployees(Model model) {
        try {
            ArrayList<ProjectEmployee> allPEs = projectEmployeeService.retrieveAll();
            model.addAttribute("projectEmployees", allPEs);
            return "show-all-project-employees-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/all/{id}")
    public String getControllerGetProjectEmployeeById(@PathVariable("id") int id, Model model) {
        try {
            ProjectEmployee pe = projectEmployeeService.retrieveById(id);
            model.addAttribute("projectEmployee", pe);
            return "show-project-employee-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateProjectEmployeeById(@PathVariable("id") int id, Model model) {
        try {
            ProjectEmployee pe = projectEmployeeService.retrieveById(id);
            model.addAttribute("projectEmployee", pe);
            model.addAttribute("employees", employeeService.retrieveAll());
            model.addAttribute("projects", projectService.retrieveAll());
            model.addAttribute("startDate", pe.getStartDate().toString());
            model.addAttribute("endDate", pe.getEndDate().toString());
            return "update-project-employee-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateProjectEmployeeById(
            @Valid @ModelAttribute("projectEmployee") ProjectEmployee projectEmployee,
            BindingResult result,
            @PathVariable("id") int id,
            Model model) {

        if (result.hasErrors()) {
            try {
            	projectEmployee.setIdProjectEmployee(id);
                model.addAttribute("employees", employeeService.retrieveAll());
                model.addAttribute("projects", projectService.retrieveAll());
                model.addAttribute("startDate", projectEmployee.getStartDate().toString());
                model.addAttribute("endDate", projectEmployee.getEndDate().toString());
            } catch (Exception e) {
                model.addAttribute("package", e.getMessage());
                return "show-error-page";
            }
            return "update-project-employee-page";
        }

        try {
            projectEmployeeService.updateById(
                    id,
                    projectEmployee.getPosition(),
                    projectEmployee.getStartDate(),
                    projectEmployee.getEndDate(),
                    projectEmployee.getEmployee(),
                    projectEmployee.getProject()
            );
            return "redirect:/projectEmployee/CRUD/all";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/delete/{id}")
    public String getControllerDeleteProjectEmployeeById(@PathVariable("id") int id, Model model) {
        try {
            projectEmployeeService.deleteById(id);
            model.addAttribute("projectEmployees", projectEmployeeService.retrieveAll());
            return "show-all-project-employees-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }
}
