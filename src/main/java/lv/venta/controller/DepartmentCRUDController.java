package lv.venta.controller;

import java.util.ArrayList;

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
import lv.venta.service.ICRUDDepartmentService;

@Controller
@RequestMapping("department/CRUD") // localhost:8081/department/CRUD
public class DepartmentCRUDController {

	private static final String ATTR_DEPARTMENT = "department";

    private final ICRUDDepartmentService departmentService;

    public DepartmentCRUDController(ICRUDDepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/create")
    public String getControllerCreateDepartment(Model model) {
        model.addAttribute(ATTR_DEPARTMENT, new Department());
        return "create-department-page";
    }
	
	
	@PostMapping("/create") // localhost:8081/department/CRUD/create
	public String postControllerCreateDepartment(@Valid Department department, BindingResult result, Model model) {
		if (department == null) {
			model.addAttribute("package", "The Department is not given");
			return "show-error-page";
		}

		if (result.hasErrors()) {
			return "create-department-page";
		} else {
			try {
				departmentService.create(department.getTitle());
				return "redirect:/department/CRUD/all";
			} catch (Exception e) {
				model.addAttribute("package", e.getMessage());
				return "show-error-page";
			}
		}
	}

	@GetMapping("/all") // localhost:8081/department/CRUD/all
	public String getControllerGetAllDepartments(Model model) {
		try {
			ArrayList<Department> allDepartments = departmentService.retrieveAll();
			model.addAttribute("departments", allDepartments);
			return "show-all-departments-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all/{id}") // localhost:8081/department/CRUD/all/1
	public String getControllerGetDepartmentById(@PathVariable(name = "id") int id, Model model) {
		try {
			Department departmentById = departmentService.retrieveById(id);
			model.addAttribute(ATTR_DEPARTMENT, departmentById);
			return "show-department-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/update/{id}")
	public String getControllerUpdateDepartmentById(@PathVariable(name = "id") int id, Model model) {
		try {
			model.addAttribute(ATTR_DEPARTMENT, departmentService.retrieveById(id));
			return "update-department-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@PostMapping("/update/{id}")
	public String postControllerUpdateDepartmentById(
	        @PathVariable("id") int id,
	        @Valid @ModelAttribute("department") Department department,
	        BindingResult result,
	        Model model) {

		if (result.hasErrors()) {
			department.setIdDepartment(id);
			model.addAttribute(ATTR_DEPARTMENT, department);
			return "update-department-page";
		}

		try {
			departmentService.updateById(id, department.getTitle());

			return "redirect:/department/CRUD/all";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}
	
	
	//@PreAuthorize("hasAuthority('ADMIN')")
	@GetMapping("/delete/{id}") // localhost:8081/department/CRUD/delete/2
	public String getControllerDeleteById(@PathVariable(name = "id") int id, Model model) {
		try {
			departmentService.deleteById(id);
			model.addAttribute("departments", departmentService.retrieveAll());
			return "show-all-departments-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

}
