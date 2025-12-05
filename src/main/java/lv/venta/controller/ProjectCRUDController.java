package lv.venta.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import lv.venta.model.Employee;
import lv.venta.model.Project;
import lv.venta.service.ICRUDProjectService;
import lv.venta.service.ICRUDEmployeeService;

@Controller
@RequestMapping("/project/CRUD")//localhost:8081/project/CRUD
public class ProjectCRUDController {

    @Autowired
    private ICRUDProjectService projectService;

    @Autowired
    private ICRUDEmployeeService employeeService;

    @GetMapping("/create")//localhost:8081/project/CRUD/create
    public String getControllerCreateProject(Model model) throws Exception {
    	model.addAttribute("project", new Project());
        model.addAttribute("employees", employeeService.retrieveAll());
        return "create-project-page";
    }

    @PostMapping("/create")
    public String postControllerCreateProject(
            @Valid Project project,
            BindingResult result,
            Model model) {
    	
        if (project == null) {
            model.addAttribute("package", "The Project object is not provided");
            return "show-error-page";
        }

        if (result.hasErrors()) {
            try {
                model.addAttribute("employees", employeeService.retrieveAll());
            } catch (Exception e) {
                model.addAttribute("package", e.getMessage());
                return "show-error-page";
            }
            return "create-project-page";
        }

        try {
            projectService.create(
                    project.getTitle(),
                    project.getNumber(),
                    project.getStartDate(),
                    project.getEndDate(),
                    project.getLeaveApprover());
            return "redirect:/project/CRUD/all";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/all")//localhost:8081/project/CRUD/all
    public String getControllerGetAllProjects(Model model) {
        try {
            ArrayList<Project> allProjects = projectService.retrieveAll();
            model.addAttribute("projects", allProjects);
            return "show-all-projects-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @GetMapping("/all/{id}")//localhost:8081/project/CRUD/all/1
    public String getControllerGetProjectById(@PathVariable("id") int id, Model model) {
        try {
            Project projectById = projectService.retrieveById(id);
            model.addAttribute("project", projectById);
            return "show-project-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }


    @GetMapping("/update/{id}/{leaveApproverId}")//localhost:8081/project/CRUD/update/1/1
    public String getControllerUpdateProjectById(@PathVariable("id") int id, @PathVariable("leaveApproverId") int leaveApproverId, Model model) {
        try {
            Project foundProject = projectService.retrieveById(id);
            model.addAttribute("project", foundProject);
            model.addAttribute("employees", employeeService.retrieveAll());
            model.addAttribute("startDate", foundProject.getStartDate().toString());
            model.addAttribute("endDate", foundProject.getEndDate().toString());
            return "update-project-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }

    @PostMapping("/update/{id}/{leaveApproverId}")
    public String postControllerUpdateProjectById(
            @Valid Project project,
            BindingResult result,
            @PathVariable("leaveApproverId") int leaveApproverId,
            @PathVariable("id") int id,
            Model model) throws Exception {
    	
    	System.out.println(project);
    	
        if (result.hasErrors()) {
        	project.setIdProject(id);
        	model.addAttribute("project", project);
            model.addAttribute("employees", employeeService.retrieveAll());

            model.addAttribute("startDate", project.getStartDate().toString());
            model.addAttribute("endDate", project.getEndDate().toString());
            return "update-project-page";
        }

        try {
            
            Employee leaveApprover = employeeService.retrieveById(leaveApproverId);
            project.setLeaveApprover(leaveApprover);

           
            projectService.updateById(
                    id,
                    project.getTitle(),
                    project.getNumber(),
                    project.getStartDate(),
                    project.getEndDate(),
                    leaveApprover
            );

            return "redirect:/project/CRUD/all";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }





    @GetMapping("/delete/{id}")//localhost:8081/project/CRUD/delete/2
    public String getControllerDeleteProjectById(@PathVariable("id") int id, Model model) {
        try {
            projectService.deleteById(id);
            model.addAttribute("projects", projectService.retrieveAll());
            return "show-all-projects-page";
        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            return "show-error-page";
        }
    }
}
