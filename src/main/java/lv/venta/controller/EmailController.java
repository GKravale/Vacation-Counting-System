package lv.venta.controller;

import java.io.File;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lv.venta.model.Employee;
import lv.venta.service.ICRUDEmployeeService;
import lv.venta.service.impl.EmailSendingServiceImpl;


@Controller
public class EmailController {
	@Autowired
	EmailSendingServiceImpl emailService = new EmailSendingServiceImpl();
	
	@Autowired
	ICRUDEmployeeService employeeService;
	
	/*@GetMapping("/email")
	public String sendEmail(Model model) {
		
		ArrayList<String> emails = new ArrayList<String>();
		
		try {
			for (Employee dal: employeeService.retrieveAll()) {
				emails.add(dal.getEpasts());
			}
			
			for (String email : emails) {
				emailService.sendSimpleMsg("viktorijastolenkova3@gmail.com", email, "Test message", "Test message sent", new File("src\\main\\resources\\rikojums.docx"));
			}
			
			model.addAttribute("package", "Emails sent.");
			return "info";
		} catch (Exception e) {
			model.addAttribute("package", e.getMessage());
			return "error-page";
		}
		
	}*/
	
	/*@GetMapping("/email")
	public String showEmailPage(Model model) {

	    File folder = new File("C:\\Users\\stole\\Desktop\\ProgInz\\VacationCountingSystem\\");
	    File[] files = folder.listFiles((dir, name) -> name.endsWith(".docx"));

	    ArrayList<String> fileNames = new ArrayList<>();

	    if (files != null) {
	        for (File f : files) {
	            fileNames.add(f.getName());
	        }
	    }

	    model.addAttribute("files", fileNames);

	    return "email-page";
	}

	
	@GetMapping("/email/send")
	public String sendEmail(@RequestParam String filename, Model model) {

	    try {
	        File file = new File("C:\\Users\\stole\\Desktop\\ProgInz\\VacationCountingSystem\\" + filename);

	        for (Employee dal : employeeService.retrieveAll()) {
	            emailService.sendSimpleMsg(
	                "viktorijastolenkova3@gmail.com",
	                dal.getEpasts(),
	                "Test message",
	                "Test message sent",
	                file
	            );
	        }

	        model.addAttribute("package", "Emails sent.");
	        return "info";

	    } catch (Exception e) {
	        model.addAttribute("package", e.getMessage());
	        return "error-page";
	    }
	}*/


}
