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
import lv.venta.model.ScienceBaseElection;
import lv.venta.service.ICRUDEmployeeService;
import lv.venta.service.ICRUDScienceBaseService;
import lv.venta.service.ICRUDScienceBaseElectionService;

@Controller
@RequestMapping("scienceBaseElection/CRUD") // localhost:8081/scienceBaseElection/CRUD
public class ScienceBaseElectionCRUDController {

	@Autowired
	private ICRUDScienceBaseElectionService electionService;

	@Autowired
	private ICRUDEmployeeService employeeService;

	@Autowired
	private ICRUDScienceBaseService scienceBaseService;

	@GetMapping("/create") // localhost:8081/scienceBaseElection/CRUD/create
	public String getControllerCreateScienceBaseElection(Model model) {
		ScienceBaseElection election = new ScienceBaseElection();
		model.addAttribute("scienceBaseElection", election);

		try {
			model.addAttribute("employees", employeeService.retrieveAll());
			model.addAttribute("scienceBases", scienceBaseService.retrieveAll());
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}

		return "create-science-base-election-page";
	}

	@PostMapping("/create")
	public String postControllerCreateScienceBaseElection(@Valid ScienceBaseElection scienceBaseElection,
			BindingResult result, Model model) {

		if (scienceBaseElection == null) {
			model.addAttribute("package", "ScienceBaseElection object is missing");
			return "show-error-page";
		}

		if (result.hasErrors()) {
			try {
				model.addAttribute("employees", employeeService.retrieveAll());
				model.addAttribute("scienceBases", scienceBaseService.retrieveAll());
			} catch (Exception e) {
				model.addAttribute("package", e.getMessage());
				return "show-error-page";
			}

			return "create-science-base-election-page";
		}

		try {
			electionService.create(scienceBaseElection.getScienceBase(), scienceBaseElection.getEmployee(),
					scienceBaseElection.getStartDate(), scienceBaseElection.getEndDate());

			return "redirect:/scienceBaseElection/CRUD/all";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all") // localhost:8081/scienceBaseElection/CRUD/all
	public String getControllerGetAllScienceBaseElections(Model model) {
		try {
			ArrayList<ScienceBaseElection> all = electionService.retrieveAll();
			model.addAttribute("scienceBaseElections", all);
			return "show-all-science-base-elections-page";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/all/{id}") // localhost:8081/scienceBaseElection/CRUD/all/1
	public String getControllerGetScienceBaseElectionById(@PathVariable("id") int id, Model model) {
		try {
			ScienceBaseElection found = electionService.retrieveById(id);
			model.addAttribute("scienceBaseElection", found);
			return "show-science-base-election-page";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/update/{id}") // localhost:8081/scienceBaseElection/CRUD/update/1
	public String getControllerUpdateScienceBaseElection(@PathVariable("id") int id, Model model) {
		try {
			ScienceBaseElection found = electionService.retrieveById(id);

			model.addAttribute("scienceBaseElection", found);
			model.addAttribute("employees", employeeService.retrieveAll());
			model.addAttribute("scienceBases", scienceBaseService.retrieveAll());
			model.addAttribute("startDate", found.getStartDate().toString());
			model.addAttribute("endDate", found.getEndDate().toString());

			return "update-science-base-election-page";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@PostMapping("/update/{id}")
	public String postControllerUpdateScienceBaseElection(@Valid ScienceBaseElection scienceBaseElection,
			BindingResult result, @PathVariable("id") int id, Model model) {

		if (result.hasErrors()) {
			try {
				model.addAttribute("employees", employeeService.retrieveAll());
				model.addAttribute("scienceBases", scienceBaseService.retrieveAll());

				model.addAttribute("startDate", scienceBaseElection.getStartDate().toString());
				model.addAttribute("endDate", scienceBaseElection.getEndDate().toString());
			} catch (Exception e) {
				model.addAttribute("package", e.getMessage());
				return "show-error-page";
			}

			return "update-science-base-election-page";
		}

		try {
			electionService.updateById(id, scienceBaseElection.getScienceBase(), scienceBaseElection.getEmployee(),
					scienceBaseElection.getStartDate(), scienceBaseElection.getEndDate());

			return "redirect:/scienceBaseElection/CRUD/all";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}

	@GetMapping("/delete/{id}") // localhost:8081/scienceBaseElection/CRUD/delete/2
	public String getControllerDeleteScienceBaseElection(@PathVariable("id") int id, Model model) {
		try {
			electionService.deleteById(id);
			model.addAttribute("scienceBaseElections", electionService.retrieveAll());
			return "show-all-science-base-elections-page";

		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "show-error-page";
		}
	}
}
