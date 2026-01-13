package lv.venta;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import lv.venta.model.*;
import lv.venta.repo.*;

@SpringBootApplication
public class VacationCountingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(VacationCountingSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner testModeLayer(IDepartmentRepo departmentRepo, IEmployeeRepo employeeRepo,
			IStructuralUnitRepo structuralUnitRepo, IProjectRepo projectRepo, IScienceBaseRepo scienceBaseRepo,
			IScienceBaseElectionRepo scienceBaseElectionRepo, IProjectEmployeeRepo projectEmployeeRepo,
			ILeaveApplicationRepo leaveApplicationRepo, ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo,
			IProjectLeaveCalculationRepo projectLeaveCalculationRepo, IProjectLeaveOrderRepo projectLeaveOrderRepo,
			ISBLeaveApplicationApprovalRepo sBLeaveApplicationApprovalRepo,
			ISBLeaveCalculationRepo sBLeaveCalculationRepo, ISBLeaveOrderRepo sBLeaveOrderRepo,
			IMyAuthorityRepo authRepo, IMyUserRepo userRepo) {
		return new CommandLineRunner() {

			@Override
			public void run(String... args) throws Exception {

				Department d1 = new Department("Astronomu", false);
				Department d2 = new Department("Tehniskais Dienests", false);
				departmentRepo.save(d1);
				departmentRepo.save(d2);

				Employee e1 = new Employee("Karina", "Šķirmante", d1, "testa@epasts.lv", false);
				Employee e2 = new Employee("Viktorija", "Stoļenkova", d2, "testa@epasts.lv", false);
				Employee e3 = new Employee("Guna", "Kravale", d2, "testa@epasts.lv", false);
				Employee e4 = new Employee("Anna", "Liepiņa", d1, "testa@epasts.lv", false);
				employeeRepo.save(e1);
				employeeRepo.save(e2);
				employeeRepo.save(e3);
				employeeRepo.save(e4);

				StructuralUnit sU1 = new StructuralUnit("ITF", false);
				StructuralUnit sU2 = new StructuralUnit("VSRC", false);
				structuralUnitRepo.save(sU1);
				structuralUnitRepo.save(sU2);

				Project p1 = new Project("IVARS", "LZP-2022/1-0083", LocalDate.now(), LocalDate.now(), e1, false);
				Project p2 = new Project("PIEMERS", "PIEM-2022/1-0083", LocalDate.now(), LocalDate.now(), e2, false);
				Project p3 = new Project("PROJETS", "PIEM-2022/1-1111", LocalDate.now(), LocalDate.now(), e3, false);
				projectRepo.save(p1);
				projectRepo.save(p2);
				projectRepo.save(p3);

				ScienceBase sB1 = new ScienceBase("Lektors", sU1, e1, false);
				ScienceBase sB2 = new ScienceBase("Pētniece", sU1, e2, false);
				ScienceBase sB3 = new ScienceBase("Pētniece", sU2, e3, false);
				ScienceBase sB4 = new ScienceBase("Lektors", sU2, e3, false);
				scienceBaseRepo.save(sB1);
				scienceBaseRepo.save(sB2);
				scienceBaseRepo.save(sB3);
				scienceBaseRepo.save(sB4);

				ScienceBaseElection sBE1 = new ScienceBaseElection(sB1, e1, LocalDate.now(), LocalDate.now(), false);
				ScienceBaseElection sBE2 = new ScienceBaseElection(sB2, e2, LocalDate.now(), LocalDate.now(), false);
				ScienceBaseElection sBE3 = new ScienceBaseElection(sB3, e3, LocalDate.now(), LocalDate.now(), false);
				ScienceBaseElection sBE4 = new ScienceBaseElection(sB4, e4, LocalDate.now(), LocalDate.now(), false);
				scienceBaseElectionRepo.save(sBE1);
				scienceBaseElectionRepo.save(sBE2);
				scienceBaseElectionRepo.save(sBE3);
				scienceBaseElectionRepo.save(sBE4);

				ProjectEmployee pE1 = new ProjectEmployee(e1, p1, "Pētniece", LocalDate.now(), LocalDate.now(), false);
				ProjectEmployee pE2 = new ProjectEmployee(e2, p2, "Analītiķis", LocalDate.now(), LocalDate.now(),
						false);
				ProjectEmployee pE3 = new ProjectEmployee(e3, p3, "Zinātnieks", LocalDate.now(), LocalDate.now(),
						false);
				ProjectEmployee pE4 = new ProjectEmployee(e4, p1, "Zinātnieks", LocalDate.now(), LocalDate.now(),
						false);
				projectEmployeeRepo.save(pE1);
				projectEmployeeRepo.save(pE2);
				projectEmployeeRepo.save(pE3);
				projectEmployeeRepo.save(pE4);

//              LeaveApplication lApp1 = new LeaveApplication(LocalDate.now(), LocalDate.now(), LocalDate.now(), false, e1, Status.SUBMITTED);
//              leaveApplicationRepo.save(lApp1);

//              LeaveApplicationApproval lAppA1 = new LeaveApplicationApproval(LocalDate.now(), false, e1, lApp1, pE1);
//              leaveApplicationApprovalRepo.save(lAppA1);

				ProjectLeaveCalculation pLC1 = new ProjectLeaveCalculation(20.0f, 20.0f, pE1, false);
				ProjectLeaveCalculation pLC2 = new ProjectLeaveCalculation(20.0f, 20.0f, pE2, false);
				projectLeaveCalculationRepo.save(pLC1);
				projectLeaveCalculationRepo.save(pLC2);

				ProjectLeaveOrder pLO1 = new ProjectLeaveOrder("AB-123", LocalDate.now(), 2.0f, LocalDate.now(),
						LocalDate.now(), pE1, false);
				ProjectLeaveOrder pLO2 = new ProjectLeaveOrder("AB-999", LocalDate.now(), 2.0f, LocalDate.now(),
						LocalDate.now(), pE2, false);
				projectLeaveOrderRepo.save(pLO1);
				projectLeaveOrderRepo.save(pLO2);

				SBLeaveCalculation sBLC1 = new SBLeaveCalculation(20.0f, 20.0f, sBE1, false);
				SBLeaveCalculation sBLC2 = new SBLeaveCalculation(20.0f, 20.0f, sBE2, false);
				sBLeaveCalculationRepo.save(sBLC1);
				sBLeaveCalculationRepo.save(sBLC2);

				SBLeaveOrder sBLO1 = new SBLeaveOrder("AC-123", LocalDate.now(), 2.0f, LocalDate.now(), LocalDate.now(),
						sBE1, false);
				SBLeaveOrder sBLO2 = new SBLeaveOrder("AC-323", LocalDate.now(), 2.0f, LocalDate.now(), LocalDate.now(),
						sBE2, false);
				sBLeaveOrderRepo.save(sBLO1);
				sBLeaveOrderRepo.save(sBLO2);

//              SBLeaveApplicationApproval sBLAppA1 = new SBLeaveApplicationApproval(LocalDate.now(), false, e1, lApp1, sBE1);
//              sBLeaveApplicationApprovalRepo.save(sBLAppA1);

				PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
				MyAuthority auth1 = new MyAuthority("USER");
				MyAuthority auth2 = new MyAuthority("ADMIN");
				MyAuthority auth3 = new MyAuthority("USER_ACCEPT");
				MyAuthority auth4 = new MyAuthority("USER_FILTER");
				authRepo.save(auth1);
				authRepo.save(auth2);
				authRepo.save(auth3);
				authRepo.save(auth4);

				MyUser u1 = new MyUser("user", encoder.encode("user"), auth1, e1);
				MyUser u2 = new MyUser("admin", encoder.encode("admin"), auth2, e2);
				MyUser u3 = new MyUser("approver", encoder.encode("approver"), auth3, e3);
				MyUser u4 = new MyUser("filter", encoder.encode("filter"), auth4, e4);
				userRepo.save(u1);
				userRepo.save(u2);
				userRepo.save(u3);
				userRepo.save(u4);
			}
		};
	}

}
