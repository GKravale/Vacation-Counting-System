package lv.venta.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lv.venta.model.Employee;
import lv.venta.model.MyUser;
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

	@GetMapping("/profile")
	public String myProfile(@AuthenticationPrincipal org.springframework.security.core.userdetails.User principal,
			Model model) {

		if (principal == null) {
			return "redirect:/login";
		}

		MyUser user = myUserRepo.findByUsername(principal.getUsername());

		if (user == null) {
			throw new RuntimeException("Lietotājs nav atrasts DB");
		}

		Employee employee = user.getEmployee();

		model.addAttribute("employee", employee);
		model.addAttribute("projects", projectEmployeeRepo.findByEmployee(employee));
		model.addAttribute("scienceBaseElections", scienceBaseElectionRepo.findByEmployee(employee));
		model.addAttribute("leaveApplications", leaveApplicationRepo.findByEmployee(employee));
		model.addAttribute("approvals", leaveApplicationApprovalRepo.findByLeaveApplication_Employee(employee));

		return "my_profile";
	}

}
