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

import jakarta.validation.Valid;
import lv.venta.model.ScienceBase;
import lv.venta.service.ICRUDEmployeeService;
import lv.venta.service.ICRUDScienceBaseService;
import lv.venta.service.ICRUDStructuralUnitService;

@Controller
@RequestMapping("scienceBase/CRUD")//localhost:8081/scienceBase/CRUD
public class ScienceBaseCRUDController {

	@Autowired
	private ICRUDScienceBaseService scienceBaseService;

	@Autowired
	private ICRUDEmployeeService employeeService;

	@Autowired
	private ICRUDStructuralUnitService structuralUnitService;

	@GetMapping("/create")//localhost:8081/scienceBase/CRUD/create
	public String getControllerCreateScienceBase(Model model) {
		ScienceBase scienceBase = new ScienceBase();
		model.addAttribute("scienceBase", scienceBase);

		try {
			model.addAttribute("employees", employeeService.retrieveAll());
			model.addAttribute("structuralUnits", structuralUnitService.retrieveAll());
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}

		return "create-science-base-page";
	}

	@PostMapping("/create")
	public String postControllerCreateScienceBase(@Valid ScienceBase scienceBase, BindingResult result, Model model) {
		if (scienceBase == null) {
			model.addAttribute("package", "ScienceBase object is missing");
			return "show-error-page";
		}

		if (result.hasErrors()) {
			try {
				model.addAttribute("employees", employeeService.retrieveAll());
				model.addAttribute("structuralUnits", structuralUnitService.retrieveAll());
			} catch (Exception e) {
				model.addAttribute("package", e.getMessage());
				return "show-error-page";
			}

			return "create-science-base-page";
		}

		try {
			scienceBaseService.create(scienceBase.getPositionTitle(), scienceBase.getStructuralUnit(),
					scienceBase.getApprover());
			return "redirect:/scienceBase/CRUD/all";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all")//localhost:8081/scienceBase/CRUD/all
	public String getControllerGetAllScienceBases(Model model) {
		try {
			ArrayList<ScienceBase> all = scienceBaseService.retrieveAll();
			model.addAttribute("scienceBases", all);
			return "show-all-science-base-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all/{id}")//localhost:8081/scienceBase/CRUD/all/1
	public String getControllerGetScienceBaseById(@PathVariable("id") int id, Model model) {
		try {
			ScienceBase found = scienceBaseService.retrieveById(id);
			model.addAttribute("scienceBase", found);
			return "show-science-base-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/update/{id}")//localhost:8081/scienceBase/CRUD/update/1
	public String getControllerUpdateScienceBase(@PathVariable("id") int id, Model model) {
		try {
			ScienceBase found = scienceBaseService.retrieveById(id);
			model.addAttribute("scienceBase", found);
			model.addAttribute("employees", employeeService.retrieveAll());
			model.addAttribute("structuralUnits", structuralUnitService.retrieveAll());
			return "update-science-base-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@PostMapping("/update/{id}")
	public String postControllerUpdateScienceBase(@Valid ScienceBase scienceBase, BindingResult result,
			@PathVariable("id") int id, Model model) {
		if (result.hasErrors()) {
			try {
				scienceBase.setIdScienceBase(id);
				model.addAttribute("employees", employeeService.retrieveAll());
				model.addAttribute("structuralUnits", structuralUnitService.retrieveAll());
			} catch (Exception e) {
				model.addAttribute("package", e.getMessage());
				return "show-error-page";
			}

			return "update-science-base-page";
		}

		try {
			scienceBaseService.updateById(id, scienceBase.getPositionTitle(), scienceBase.getStructuralUnit(),
					scienceBase.getApprover());
			return "redirect:/scienceBase/CRUD/all";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/delete/{id}")//localhost:8081/scienceBase/CRUD/delete/2
	public String getControllerDeleteScienceBase(@PathVariable("id") int id, Model model) {
		try {
			scienceBaseService.deleteById(id);
			model.addAttribute("scienceBases", scienceBaseService.retrieveAll());
			return "show-all-science-base-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

}
