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
import lv.venta.model.Department;
import lv.venta.model.Employee;
import lv.venta.service.ICRUDEmployeeService;
import lv.venta.service.ICRUDDepartmentService;

@Controller
@RequestMapping("employee/CRUD")//localhost:8081/employee/CRUD
public class EmployeeCRUDController {

	@Autowired
	private ICRUDEmployeeService employeeService;

	@Autowired
	private ICRUDDepartmentService departmentService;

	@GetMapping("/create")//localhost:8081/employee/CRUD/create
	public String getControllerCreateEmployee(Model model) throws Exception {
		model.addAttribute("employee", new Employee());
	    model.addAttribute("departments", departmentService.retrieveAll());
	    return "create-employee-page";
	}

	@PostMapping("/create")
	public String postControllerCreateEmployee(@Valid Employee employee, BindingResult result, int departmentId, Model model) throws Exception {
		if (result.hasErrors()) {
			model.addAttribute("departments", departmentService.retrieveAll());
            return "create-employee-page";
        }

        try {
            Department dept = departmentService.retrieveById(departmentId);
            employeeService.create(employee.getName(), employee.getSurname(), dept, employee.getEpasts());
            return "redirect:/employee/CRUD/all";

        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            model.addAttribute("departmentError", e.getMessage());
            return "show-error-page";
        }
    
	}

	@GetMapping("/all")//localhost:8081/employee/CRUD/all
	public String getControllerGetAllEmployees(Model model) {
		try {
			ArrayList<Employee> allEmployees = employeeService.retrieveAll();
			model.addAttribute("employees", allEmployees);
			return "show-all-employees-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all/{id}")//localhost:8081/employee/CRUD/all/1
	public String getControllerGetEmployeeById(@PathVariable("id") int id, Model model) {
		try {
			Employee found = employeeService.retrieveById(id);
			model.addAttribute("employee", found);
			return "show-employee-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/update/{id}")//localhost:8081/employee/CRUD/update/1
	public String getControllerUpdateEmployee(@PathVariable("id") int id, Model model) {
		 try {
		        model.addAttribute("employee", employeeService.retrieveById(id));
		        model.addAttribute("departments", departmentService.retrieveAll());
		        return "update-employee-page";
		    } catch (Exception e) {
		        model.addAttribute("package", e.getMessage());
		        return "show-error-page";
		    }
	}

	@PostMapping("/update/{id}")
	public String postControllerUpdateEmployee(@Valid @ModelAttribute("employee") Employee employee, BindingResult result, int departmentId,
			@PathVariable("id") int id, Model model) throws Exception {
		if (result.hasErrors()) {
			employee.setIdEmployee(id);
			model.addAttribute("employee", employee);
			model.addAttribute("departments", departmentService.retrieveAll());
			model.addAttribute("selectedDepartmentId", departmentId);
            return "update-employee-page";
        }

        try {
            Department dept = departmentService.retrieveById(departmentId);
            employeeService.updateById(id, employee.getName(), employee.getSurname(), dept);

            return "redirect:/employee/CRUD/all";

        } catch (Exception e) {
            model.addAttribute("package", e.getMessage());
            model.addAttribute("departmentError", e.getMessage());
            return "show-error-page";
        }
	}

	@GetMapping("/delete/{id}")//localhost:8081/employee/CRUD/delete/2
	public String getControllerDeleteEmployee(@PathVariable("id") int id, Model model) {
		try {
			employeeService.deleteById(id);
			model.addAttribute("employees", employeeService.retrieveAll());
			return "show-all-employees-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

}
