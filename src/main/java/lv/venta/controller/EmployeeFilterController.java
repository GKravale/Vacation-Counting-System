package lv.venta.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lv.venta.model.Employee;
import lv.venta.repo.ILeaveApplicationApprovalRepo;
import lv.venta.repo.ILeaveApplicationRepo;
import lv.venta.service.ICRUDEmployeeService;
import lv.venta.service.IEmployeeFilterService;

import java.util.List;

@Controller
@RequestMapping("/employee/filter")
public class EmployeeFilterController {

	@Autowired
	private IEmployeeFilterService filterService;

	@Autowired
	private ICRUDEmployeeService employeeService;

	@Autowired
	private ILeaveApplicationRepo leaveApplicationRepo;

	@Autowired
	private ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo;

	@GetMapping("/surname")
	public String getSurnamePage(@RequestParam(required = false) String surname, Model model) {
		model.addAttribute("employees", filterService.filterBySurname(surname));
		model.addAttribute("searchedValue", surname);
		return "employee-filter-surname";
	}

	@PostMapping("/surname")
	public String filterBySurname(@RequestParam String surname) {
		String encoded = URLEncoder.encode(surname, StandardCharsets.UTF_8);
		return "redirect:/employee/filter/surname?surname=" + encoded;
	}

	@GetMapping("/department")
	public String getDepartmentPage(@RequestParam(required = false) String department, Model model) {
		model.addAttribute("employees", filterService.filterByDepartment(department));
		model.addAttribute("searchedValue", department);
		return "employee-filter-department";

	}

	@PostMapping("/department")
	public String filterByDepartment(@RequestParam String department) {
		String encoded = URLEncoder.encode(department, StandardCharsets.UTF_8);
		return "redirect:/employee/filter/department?department=" + encoded;

	}

	@GetMapping("/project")
	public String getProjectPage(@RequestParam(required = false) String project, Model model) {
		model.addAttribute("employees", filterService.filterByProject(project));
		model.addAttribute("searchedValue", project);
		return "employee-filter-project";
	}

	@PostMapping("/project")
	public String filterByProject(@RequestParam String project) {
		String encoded = URLEncoder.encode(project, StandardCharsets.UTF_8);
		return "redirect:/employee/filter/project?project=" + encoded;
	}

	@GetMapping("/sciencebase")
	public String getScienceBasePage(@RequestParam(required = false) String scienceBase, Model model) {
		model.addAttribute("employees", filterService.filterByScienceBase(scienceBase));
		model.addAttribute("searchedValue", scienceBase);
		return "employee-filter-sciencebase";
	}

	@PostMapping("/sciencebase")
	public String filterByScienceBase(@RequestParam String scienceBase) {
		String encoded = URLEncoder.encode(scienceBase, StandardCharsets.UTF_8);
		return "redirect:/employee/filter/sciencebase?scienceBase=" + encoded;
	}

	@GetMapping("/information/{id}")
	public String getEmployeeInformationPage(@PathVariable int id, Model model) {

		try {
			Employee found = employeeService.retrieveById(id);

			model.addAttribute("employee", found);

			model.addAttribute("leaveApplications", leaveApplicationRepo.findByEmployee(found));

			model.addAttribute("approvals", leaveApplicationApprovalRepo.findByLeaveApplication_Employee(found));

			return "employee-information";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}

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
