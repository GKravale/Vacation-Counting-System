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
import lv.venta.model.StructuralUnit;
import lv.venta.service.ICRUDStructuralUnitService;

@Controller
@RequestMapping("structuralUnit/CRUD") //localhost:8081/structuralUnit/CRUD
public class StructuralUnitCRUDController {

	@Autowired
	private ICRUDStructuralUnitService structuralUnitService;

	@GetMapping("/create")//localhost:8081/structuralUnit/CRUD/create
	public String getControllerCreateStructuralUnit(Model model) {
		StructuralUnit structuralUnit = new StructuralUnit();
		model.addAttribute("structuralUnit", structuralUnit);
		return "create-structural-unit-page";
	}

	@PostMapping("/create")
	public String postControllerCreateStructuralUnit(@Valid StructuralUnit structuralUnit, BindingResult result,
			Model model) {
		if (structuralUnit == null) {
			model.addAttribute("package", "StructuralUnit object is missing");
			return "show-error-page";
		}

		if (result.hasErrors()) {
			return "create-structural-unit-page";
		}

		try {
			structuralUnitService.create(structuralUnit.getTitle());
			return "redirect:/structuralUnit/CRUD/all";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all")//localhost:8081/structuralUnit/CRUD/all
	public String getControllerGetAllStructuralUnits(Model model) {
		try {
			ArrayList<StructuralUnit> allUnits = structuralUnitService.retrieveAll();
			model.addAttribute("structuralUnits", allUnits);
			return "show-all-structural-units-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all/{id}")//localhost:8081/structuralUnit/CRUD/all/1
	public String getControllerGetStructuralUnitById(@PathVariable("id") int id, Model model) {
		try {
			StructuralUnit found = structuralUnitService.retrieveById(id);
			model.addAttribute("structuralUnit", found);
			return "show-structural-unit-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/update/{id}")//localhost:8081/structuralUnit/CRUD/update/1
	public String getControllerUpdateStructuralUnit(@PathVariable("id") int id, Model model) {
		try {
			StructuralUnit found = structuralUnitService.retrieveById(id);
			model.addAttribute("structuralUnit", found);
			return "update-structural-unit-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@PostMapping("/update/{id}")
	public String postControllerUpdateStructuralUnit(@Valid @ModelAttribute("structuralUnit") StructuralUnit structuralUnit, BindingResult result,
			@PathVariable("id") int id, Model model) {
		if (result.hasErrors()) {
			structuralUnit.setIdStructuralUnit(id);
			model.addAttribute("structuralUnit", structuralUnit);
			return "update-structural-unit-page";
		}

		try {
			structuralUnitService.updateById(id, structuralUnit.getTitle());
			return "redirect:/structuralUnit/CRUD/all";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/delete/{id}")//localhost:8081/structuralUnit/CRUD/delete/2
	public String getControllerDeleteStructuralUnit(@PathVariable("id") int id, Model model) {
		try {
			structuralUnitService.deleteById(id);
			model.addAttribute("structuralUnits", structuralUnitService.retrieveAll());
			return "show-all-structural-units-page";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

}
