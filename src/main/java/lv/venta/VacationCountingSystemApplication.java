package lv.venta;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import lv.venta.model.*;
import lv.venta.repo.*;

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
            IProjectEmployee projectEmployeeRepo,
            ILeaveApplicationRepo leaveApplicationRepo,
            ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo,
            IProjectLeaveCalculationRepo projectLeaveCalculationRepo,
            IProjectLeaveOrderRepo projectLeaveOrderRepo,
            ISBLeaveApplicationApprovalRepo sBLeaveApplicationApprovalRepo,
            ISBLeaveCalculationRepo sBLeaveCalculationRepo,
            ISBLeaveOrderRepo sBLeaveOrderRepo) {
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

                LeaveApplication lApp1 = new LeaveApplication(LocalDate.now(), LocalDate.now(), LocalDate.now(), false, e1);
                leaveApplicationRepo.save(lApp1);

                LeaveApplicationApproval lAppA1 = new LeaveApplicationApproval(LocalDate.now(), false, e1, lApp1, pE1);
                leaveApplicationApprovalRepo.save(lAppA1);

                ProjectLeaveCalculation pLC1 = new ProjectLeaveCalculation(3.0f,2.0f, pE1);
                projectLeaveCalculationRepo.save(pLC1);

                ProjectLeaveOrder pLO1 = new ProjectLeaveOrder("AB-123", LocalDate.now(), 2.0f, LocalDate.now(), LocalDate.now(), pE1);
                projectLeaveOrderRepo.save(pLO1);

                SBLeaveCalculation sBLC1 = new SBLeaveCalculation(3.0f, 2.0f, sBE1);
                sBLeaveCalculationRepo.save(sBLC1);

                SBLeaveOrder sBLO1 = new SBLeaveOrder("AC-123", LocalDate.now(), 2.0f, LocalDate.now(), LocalDate.now(), sBE1);
                sBLeaveOrderRepo.save(sBLO1);

                SBLeaveApplicationApproval sBLAppA1 = new SBLeaveApplicationApproval(LocalDate.now(), false, e1, lApp1, sBE1);
                sBLeaveApplicationApprovalRepo.save(sBLAppA1);

            }
        };
    }

}
