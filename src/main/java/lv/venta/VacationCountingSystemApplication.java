package lv.venta;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import lv.venta.model.Department;
import lv.venta.model.Employee;
import lv.venta.model.MyAuthority;
import lv.venta.model.MyUser;
import lv.venta.model.Project;
import lv.venta.model.ProjectEmployee;
import lv.venta.model.ScienceBase;
import lv.venta.model.ScienceBaseElection;
import lv.venta.model.StructuralUnit;
import lv.venta.repo.IDepartmentRepo;
import lv.venta.repo.IEmployeeRepo;
import lv.venta.repo.IMyAuthorityRepo;
import lv.venta.repo.IMyUserRepo;
import lv.venta.repo.IProjectEmployeeRepo;
import lv.venta.repo.IProjectRepo;
import lv.venta.repo.IScienceBaseElectionRepo;
import lv.venta.repo.IScienceBaseRepo;
import lv.venta.repo.IStructuralUnitRepo;

@SpringBootApplication
public class VacationCountingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(VacationCountingSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner testModeLayer(IDepartmentRepo departmentRepo, IEmployeeRepo employeeRepo,
			IStructuralUnitRepo structuralUnitRepo, IProjectRepo projectRepo, IScienceBaseRepo scienceBaseRepo,
			IScienceBaseElectionRepo scienceBaseElectionRepo, IProjectEmployeeRepo projectEmployeeRepo,
			IMyAuthorityRepo authRepo, IMyUserRepo userRepo) {
		return new CommandLineRunner() {

			@Override
			public void run(String... args) throws Exception {
				Department d1 = new Department("Astronomu", false);
				Department d2 = new Department("Tehniskais Dienests", false);
				departmentRepo.save(d1);
				departmentRepo.save(d2);

				Employee e1 = new Employee("Karina", "Šķirmante", d1, false);
				Employee e2 = new Employee("Viktorija", "Stoļenkova", d2, false);
				employeeRepo.save(e1);
				employeeRepo.save(e2);

				StructuralUnit sU1 = new StructuralUnit("ITF", false);
				StructuralUnit sU2 = new StructuralUnit("VSRC", false);
				structuralUnitRepo.save(sU1);
				structuralUnitRepo.save(sU2);

				Project p1 = new Project("IVARS", "LZP-2022/1-0083", LocalDate.now(), LocalDate.now(), e1, false);
				Project p2 = new Project("PIEMERS", "PIEM-2022/1-0083", LocalDate.now(), LocalDate.now(), e2, false);
				projectRepo.save(p1);
				projectRepo.save(p2);

				ScienceBase sB1 = new ScienceBase("Lektors", sU1, e1, false);
				ScienceBase sB2 = new ScienceBase("Pētniece", sU1, e2, false);
				scienceBaseRepo.save(sB1);
				scienceBaseRepo.save(sB2);

				ScienceBaseElection sBE1 = new ScienceBaseElection(sB1, e1, LocalDate.now(), LocalDate.now(), false);
				ScienceBaseElection sBE2 = new ScienceBaseElection(sB2, e2, LocalDate.now(), LocalDate.now(), false);
				scienceBaseElectionRepo.save(sBE1);
				scienceBaseElectionRepo.save(sBE2);

				ProjectEmployee pE1 = new ProjectEmployee(e1, p1, "Pētniece", LocalDate.now(), LocalDate.now(), false);
				ProjectEmployee pE2 = new ProjectEmployee(e2, p2, "Analītiķis", LocalDate.now(), LocalDate.now(),
						false);
				projectEmployeeRepo.save(pE1);
				projectEmployeeRepo.save(pE2);

				PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
				MyAuthority auth1 = new MyAuthority("USER");
				MyAuthority auth2 = new MyAuthority("ADMIN");
				authRepo.save(auth1);
				authRepo.save(auth2);

				MyUser u1 = new MyUser("user", encoder.encode("user"), auth1);
				MyUser u2 = new MyUser("admin", encoder.encode("admin"), auth2);
				userRepo.save(u1);
				userRepo.save(u2);

			}
		};
	}

}
