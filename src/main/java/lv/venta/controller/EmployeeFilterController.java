package lv.venta.controller;

import lv.venta.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lv.venta.service.IEmployeeFilterService;

import java.util.List;

@Controller
@RequestMapping("/employee/filter")
public class EmployeeFilterController {

	@Autowired
	private IEmployeeFilterService filterService;

	@GetMapping("/surname")
	public String getSurnamePage() {
		return "employee-filter-surname";
	}

	@PostMapping("/surname")
	public String filterBySurname(@RequestParam String surname, Model model) {
		model.addAttribute("employees", filterService.filterBySurname(surname));
		model.addAttribute("searchedValue", surname);
		return "employee-filter-surname";
	}

	@GetMapping("/department")
	public String getDepartmentPage() {
		return "employee-filter-department";
	}

	@PostMapping("/department")
	public String filterByDepartment(@RequestParam String department, Model model) {
		model.addAttribute("employees", filterService.filterByDepartment(department));
		model.addAttribute("searchedValue", department);
		return "employee-filter-department";
	}

	@GetMapping("/project")
	public String getProjectPage() {
		return "employee-filter-project";
	}

	@PostMapping("/project")
	public String filterByProject(@RequestParam String project, Model model) {
		model.addAttribute("employees", filterService.filterByProject(project));
		model.addAttribute("searchedValue", project);
		return "employee-filter-project";
	}

	@GetMapping("/sciencebase")
	public String getScienceBasePage() {
		return "employee-filter-sciencebase";
	}

	@PostMapping("/sciencebase")
	public String filterByScienceBase(@RequestParam String scienceBase, Model model) {
		model.addAttribute("employees", filterService.filterByScienceBase(scienceBase));
		model.addAttribute("searchedValue", scienceBase);
		return "employee-filter-sciencebase";
	}

    @GetMapping("/elected")
    public String filterEmployees(@RequestParam(defaultValue = "elected") String mode, Model model) {

        List<Employee> employees;

        if (mode.equals("non-elected")) {
            employees = filterService.getNonElectedEmployeesToday();
        } else {
            employees = filterService.getElectedEmployeesToday();
        }

        model.addAttribute("employees", employees);
        model.addAttribute("mode", mode);

        return "employee-filter-election-page";
    }
}
