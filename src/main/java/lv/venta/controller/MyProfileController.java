package lv.venta.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;
import lv.venta.model.Employee;
import lv.venta.model.MyUser;
import lv.venta.repo.IDepartmentRepo;
import lv.venta.repo.IEmployeeRepo;
import lv.venta.repo.ILeaveApplicationApprovalRepo;
import lv.venta.repo.ILeaveApplicationRepo;
import lv.venta.repo.IMyUserRepo;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.repo.IScienceBaseElectionRepo;

@Controller
@RequestMapping("/my")
public class MyProfileController {

	@Autowired
	private IProjectEmployeeRepo projectEmployeeRepo;

	@Autowired
	private IScienceBaseElectionRepo scienceBaseElectionRepo;

	@Autowired
	private ILeaveApplicationRepo leaveApplicationRepo;

	@Autowired
	private ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo;

	@Autowired
	private IMyUserRepo myUserRepo;

	@Autowired
	private IEmployeeRepo employeeRepo;

	@Autowired
	private IDepartmentRepo departmentRepo;

	@GetMapping("/profile")
	public String myProfile(Model model, Principal principal) {
		MyUser user = myUserRepo.findByUsername(principal.getName());
		Employee employee = user.getEmployee();

		model.addAttribute("employee", employee);
		model.addAttribute("user", user);

		model.addAttribute("editMode", false);

		if (employee.isNeedsProfileUpdate()) {
			model.addAttribute("profileMessage", "Lūdzu, precizējiet savus datus.");
		}

		model.addAttribute("departments", departmentRepo.findAll());
		model.addAttribute("projects", projectEmployeeRepo.findByEmployee(employee));
		model.addAttribute("scienceBaseElections", scienceBaseElectionRepo.findByEmployee(employee));
		model.addAttribute("leaveApplications", leaveApplicationRepo.findByEmployee(employee));
		model.addAttribute("approvals", leaveApplicationApprovalRepo.findByLeaveApplication_Employee(employee));

		return "my_profile";
	}

	@PostMapping("/profile/save")
	public String saveProfile(@Valid @ModelAttribute("employee") Employee employeeForm, BindingResult result,
			Model model, Principal principal) {

		MyUser user = myUserRepo.findByUsername(principal.getName());
		Employee employee = user.getEmployee();

		if (result.hasErrors()) {

			model.addAttribute("employee", employeeForm);
			model.addAttribute("user", user);
			model.addAttribute("departments", departmentRepo.findAll());
			model.addAttribute("projects", projectEmployeeRepo.findByEmployee(employee));
			model.addAttribute("scienceBaseElections", scienceBaseElectionRepo.findByEmployee(employee));
			model.addAttribute("leaveApplications", leaveApplicationRepo.findByEmployee(employee));
			model.addAttribute("approvals", leaveApplicationApprovalRepo.findByLeaveApplication_Employee(employee));

			model.addAttribute("editMode", true);

			return "my_profile";
		}

		employee.setName(employeeForm.getName());
		employee.setSurname(employeeForm.getSurname());

		if (employeeForm.getDepartment() != null) {

			int depId = employeeForm.getDepartment().getIdDepartment();
			employee.setDepartment(departmentRepo.findById(depId).orElse(null));
		}

		employee.setNeedsProfileUpdate(false);

		employeeRepo.save(employee);

		return "redirect:/my/profile";
	}

}
