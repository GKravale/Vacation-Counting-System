package lv.venta;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import lv.venta.model.Department;
import lv.venta.model.Employee;
import lv.venta.model.Project;
import lv.venta.model.ProjectEmployee;
import lv.venta.model.ScienceBase;
import lv.venta.model.ScienceBaseElection;
import lv.venta.model.StructuralUnit;
import lv.venta.repo.IDepartmentRepo;
import lv.venta.repo.IEmployeeRepo;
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
	public CommandLineRunner testModeLayer(
			IDepartmentRepo departmentRepo,
			IEmployeeRepo employeeRepo,
			IStructuralUnitRepo structuralUnitRepo,
			IProjectRepo projectRepo,
			IScienceBaseRepo scienceBaseRepo,
			IScienceBaseElectionRepo scienceBaseElectionRepo,
			IProjectEmployeeRepo projectEmployeeRepo) {
		return new CommandLineRunner() {

			@Override
			public void run(String... args) throws Exception {
				Department d1 = new Department("Astronomu");
				departmentRepo.save(d1);
				
				Employee e1 = new Employee("Karina", "Šķirmante", d1);
				employeeRepo.save(e1);
				
				StructuralUnit sU1 = new StructuralUnit("ITF");
				structuralUnitRepo.save(sU1);
				
				Project p1 = new Project("IVARS", "LZP-2022/1-0083", LocalDate.now(), LocalDate.now(), e1);
				projectRepo.save(p1);
				
				ScienceBase sB1 = new ScienceBase("Lektors", sU1, e1);
				scienceBaseRepo.save(sB1);
				
				ScienceBaseElection sBE1 = new ScienceBaseElection(sB1, e1, LocalDate.now(), LocalDate.now());
				scienceBaseElectionRepo.save(sBE1);
				
				ProjectEmployee pE1 = new ProjectEmployee(e1, p1, "Pētniece", LocalDate.now(), LocalDate.now());
				projectEmployeeRepo.save(pE1);
				

			}
		};
	}

}
