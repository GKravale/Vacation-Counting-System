package lv.venta.controller;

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
import lv.venta.service.ICRUDProjectService;
import lv.venta.service.ICRUDProjectEmployeeService;

@Controller
@RequestMapping("projectEmployee/CRUD")//localhost:8081/projectEmployee/CRUD
public class ProjectEmployeeCRUDController {

    @Autowired
    private ICRUDProjectEmployeeService projectEmployeeService;

    @Autowired
    private ICRUDEmployeeService employeeService;

    @Autowired
    private ICRUDProjectService projectService;

    @GetMapping("/create")//localhost:8081/projectEmployee/CRUD/create
    public String getControllerCreateProjectEmployee(Model model) {
        ProjectEmployee projectEmployee = new ProjectEmployee();
        model.addAttribute("projectEmployee", projectEmployee);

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
            model.addAttribute("package", "ProjectEmployee object is missing");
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
                    projectEmployee.getEmployee(),
                    projectEmployee.getProject(),
                    projectEmployee.getPosition(),
                    projectEmployee.getStartDate(),
                    projectEmployee.getEndDate()
            );

            return "redirect:/projectEmployee/CRUD/all";

        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/all")//localhost:8081/projectEmployee/CRUD/all
    public String getControllerGetAllProjectEmployees(Model model) {
        try {
            ArrayList<ProjectEmployee> all = projectEmployeeService.retrieveAll();
            model.addAttribute("projectEmployees", all);
            return "show-all-project-employees-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/all/{id}")//localhost:8081/projectEmployee/CRUD/all/1
    public String getControllerGetProjectEmployeeById(@PathVariable("id") int id, Model model) {
        try {
            ProjectEmployee found = projectEmployeeService.retrieveById(id);
            model.addAttribute("projectEmployee", found);
            return "show-project-employee-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/update/{id}")//localhost:8081/projectEmployee/CRUD/update/1
    public String getControllerUpdateProjectEmployee(@PathVariable("id") int id, Model model) {
        try {
            ProjectEmployee found = projectEmployeeService.retrieveById(id);

            model.addAttribute("projectEmployee", found);
            model.addAttribute("employees", employeeService.retrieveAll());
            model.addAttribute("projects", projectService.retrieveAll());

            return "update-project-employee-page";

        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateProjectEmployee(
            @Valid @ModelAttribute("projectEmployee") ProjectEmployee projectEmployee,
            BindingResult result,
            @PathVariable("id") int id,
            Model model) {

        if (result.hasErrors()) {
            try {
                model.addAttribute("employees", employeeService.retrieveAll());
                model.addAttribute("projects", projectService.retrieveAll());
            } catch (Exception e) {
                model.addAttribute("package", e.getMessage());
                return "show-error-page";
            }
            return "update-project-employee-page";
        }

        try {
            // No formas mēs saņemam tikai employee.idEmployee un project.idProject
            // Tagad tos ielādējam no DB, lai ProjectEmployee saņem reālus entity objektus
            Employee employeeFromDb = employeeService.retrieveById(projectEmployee.getEmployee().getIdEmployee());
            Project projectFromDb = projectService.retrieveById(projectEmployee.getProject().getIdProject());

            projectEmployee.setEmployee(employeeFromDb);
            projectEmployee.setProject(projectFromDb);

            projectEmployeeService.updateById(
                    id,
                    projectEmployee.getEmployee(),
                    projectEmployee.getProject(),
                    projectEmployee.getPosition(),
                    projectEmployee.getStartDate(),
                    projectEmployee.getEndDate());

            return "redirect:/projectEmployee/CRUD/all";

        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }


    @GetMapping("/delete/{id}")//localhost:8081/projectEmployee/CRUD/delete/2
    public String getControllerDeleteProjectEmployee(@PathVariable("id") int id, Model model) {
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
