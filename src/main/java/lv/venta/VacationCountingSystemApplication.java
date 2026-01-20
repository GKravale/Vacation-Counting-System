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
                                           IStructuralUnitRepo structuralUnitRepo, IProjectRepo projectRepo,
                                           IScienceBaseRepo scienceBaseRepo,
                                           IScienceBaseElectionRepo scienceBaseElectionRepo,
                                           IProjectEmployeeRepo projectEmployeeRepo,
                                           ILeaveApplicationRepo leaveApplicationRepo,
                                           ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo,
                                           IProjectLeaveCalculationRepo projectLeaveCalculationRepo,
                                           IProjectLeaveOrderRepo projectLeaveOrderRepo,
                                           ISBLeaveApplicationApprovalRepo sBLeaveApplicationApprovalRepo,
                                           ISBLeaveCalculationRepo sBLeaveCalculationRepo,
                                           ISBLeaveOrderRepo sBLeaveOrderRepo,
                                           IMyAuthorityRepo authRepo, IMyUserRepo userRepo,
                                           IAccountantCalendarDayRepo calendarDayRepo) {
        return new CommandLineRunner() {

            @Override
            public void run(String... args) throws Exception {

                Department d1 = new Department("Astronomu", false);
                Department d2 = new Department("Tehniskais Dienests", false);
                Department d3 = new Department("Satelīttehnoloģija", false);
                Department d4 = new Department("Administratīvā", false);
                departmentRepo.save(d1);
                departmentRepo.save(d2);
                departmentRepo.save(d3);
                departmentRepo.save(d4);

                Employee e1 = new Employee("Karina", "Šķirmante", d1, "testa@epasts.lv", false);
                Employee e2 = new Employee("Viktorija", "Stoļenkova", d2, "testa@epasts.lv", false);
                Employee e3 = new Employee("Guna", "Kravale", d2, "testa@epasts.lv", false);
                Employee e4 = new Employee("Anna", "Liepiņa", d1, "testa@epasts.lv", false);
                Employee e5 = new Employee("Ieva", "Kozlova", d2, "testa@epasts.lv", false);
                Employee e6 = new Employee("Vairis", "Caune", d4, "testa@epasts.lv", false);
                Employee e7 = new Employee("Mārcis", "Donerblics", d1, "testa@epasts.lv", false);
                Employee e8 = new Employee("Baiba", "Ziemele", d3, "testa@epasts.lv", false);
                Employee e9 = new Employee("Jānis", "Kalniņš", d4, "testa@epasts.lv", false);
                Employee e10 = new Employee("Kaspars", "Ozols", d3, "testa@epasts.lv", false);
                employeeRepo.save(e1);
                employeeRepo.save(e2);
                employeeRepo.save(e3);
                employeeRepo.save(e4);
                employeeRepo.save(e5);
                employeeRepo.save(e6);
                employeeRepo.save(e7);
                employeeRepo.save(e8);
                employeeRepo.save(e9);
                employeeRepo.save(e10);

                Employee e11 = new Employee("Andris", "Bērziņš", null, "testa@epasts.lv", false);
                e11.setPamataAmats("Vieslektors");

                StructuralUnit sU1 = new StructuralUnit("ITF", false);
                StructuralUnit sU2 = new StructuralUnit("VSRC", false);
                StructuralUnit sU3 = new StructuralUnit("EPF", false);
                StructuralUnit sU4 = new StructuralUnit("TSF", false);
                StructuralUnit sU5 = new StructuralUnit("Admin", false);
                structuralUnitRepo.save(sU1);
                structuralUnitRepo.save(sU2);
                structuralUnitRepo.save(sU3);
                structuralUnitRepo.save(sU4);
                structuralUnitRepo.save(sU5);

                Project p1 = new Project("IVARS", "LZP-2022/1-0083", LocalDate.now(), LocalDate.now(), e5, false);
                Project p2 = new Project("RADIOBLOCKS", "HORIZON-3411", LocalDate.now(), LocalDate.now(), e5, false);
                Project p3 = new Project("PROJEKTS", "PIEM-2022/1-1111", LocalDate.now(), LocalDate.now(), e3, false);
                projectRepo.save(p1);
                projectRepo.save(p2);
                projectRepo.save(p3);

                ScienceBase sB1 = new ScienceBase("Lektors", sU1, e6, false);
                ScienceBase sB2 = new ScienceBase("Pētnieks", sU2, e7, false);
                ScienceBase sB3 = new ScienceBase("Pētniece", sU2, e3, false);
				ScienceBase sB4 = new ScienceBase("Lektors", sU2, e3, false);
                scienceBaseRepo.save(sB1);
                scienceBaseRepo.save(sB2);
                scienceBaseRepo.save(sB3);
				scienceBaseRepo.save(sB4);

                ScienceBaseElection sBE1 = new ScienceBaseElection(sB1, e1, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE2 = new ScienceBaseElection(sB2, e2, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE3 = new ScienceBaseElection(sB1, e4, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE4 = new ScienceBaseElection(sB1, e8, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE5 = new ScienceBaseElection(sB2, e9, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE6 = new ScienceBaseElection(sB1, e10, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE7 = new ScienceBaseElection(sB2, e10, LocalDate.now(), LocalDate.now(), false);
                ScienceBaseElection sBE8 = new ScienceBaseElection(sB1, e6, LocalDate.now(), LocalDate.now(), false);
                scienceBaseElectionRepo.save(sBE1);
                scienceBaseElectionRepo.save(sBE2);
                scienceBaseElectionRepo.save(sBE3);
                scienceBaseElectionRepo.save(sBE4);
                scienceBaseElectionRepo.save(sBE5);
                scienceBaseElectionRepo.save(sBE6);
                scienceBaseElectionRepo.save(sBE7);
                scienceBaseElectionRepo.save(sBE8);

                ProjectEmployee pE1 = new ProjectEmployee(e1, p1, "Pētniece", LocalDate.now(), LocalDate.now(), false);
                ProjectEmployee pE2 = new ProjectEmployee(e2, p2, "Analītiķis", LocalDate.now(), LocalDate.now(),
                        false);
                ProjectEmployee pE3 = new ProjectEmployee(e4, p1, "Pētniece", LocalDate.now(), LocalDate.now(), false);
                ProjectEmployee pE4 = new ProjectEmployee(e4, p2, "Pētniece", LocalDate.now(), LocalDate.now(), false);
                ProjectEmployee pE5 = new ProjectEmployee(e8, p2, "Inženiere", LocalDate.now(), LocalDate.now(), false);
                ProjectEmployee pE6 = new ProjectEmployee(e9, p1, "Pētnieks", LocalDate.now(), LocalDate.now(), false);
                ProjectEmployee pE7 = new ProjectEmployee(e10, p1, "Pētnieks", LocalDate.now(), LocalDate.now(), false);
                ProjectEmployee pE8 = new ProjectEmployee(e10, p2, "Pētnieks", LocalDate.now(), LocalDate.now(), false);
                projectEmployeeRepo.save(pE1);
                projectEmployeeRepo.save(pE2);
                projectEmployeeRepo.save(pE3);
                projectEmployeeRepo.save(pE4);
                projectEmployeeRepo.save(pE5);
                projectEmployeeRepo.save(pE6);
                projectEmployeeRepo.save(pE7);
                projectEmployeeRepo.save(pE8);

//              LeaveApplication lApp1 = new LeaveApplication(LocalDate.now(), LocalDate.now(), LocalDate.now(),
//              false, e1, Status.SUBMITTED);
//              leaveApplicationRepo.save(lApp1);

//              LeaveApplicationApproval lAppA1 = new LeaveApplicationApproval(LocalDate.now(), false, e1, lApp1, pE1);
//              leaveApplicationApprovalRepo.save(lAppA1);

                ProjectLeaveCalculation pLC1 = new ProjectLeaveCalculation(20.0f, 20.0f, pE1, false);
                ProjectLeaveCalculation pLC2 = new ProjectLeaveCalculation(20.0f, 20.0f, pE2, false);
                ProjectLeaveCalculation pLC3 = new ProjectLeaveCalculation(20.0f, 20.0f, pE3, false);
                ProjectLeaveCalculation pLC4 = new ProjectLeaveCalculation(20.0f, 20.0f, pE4, false);
                ProjectLeaveCalculation pLC5 = new ProjectLeaveCalculation(20.0f, 20.0f, pE5, false);
                ProjectLeaveCalculation pLC6 = new ProjectLeaveCalculation(20.0f, 20.0f, pE6, false);
                ProjectLeaveCalculation pLC7 = new ProjectLeaveCalculation(20.0f, 20.0f, pE7, false);
                ProjectLeaveCalculation pLC8 = new ProjectLeaveCalculation(20.0f, 20.0f, pE8, false);
                projectLeaveCalculationRepo.save(pLC1);
                projectLeaveCalculationRepo.save(pLC2);
                projectLeaveCalculationRepo.save(pLC3);
                projectLeaveCalculationRepo.save(pLC4);
                projectLeaveCalculationRepo.save(pLC5);
                projectLeaveCalculationRepo.save(pLC6);
                projectLeaveCalculationRepo.save(pLC7);
                projectLeaveCalculationRepo.save(pLC8);

				ProjectLeaveOrder pLO1 = new ProjectLeaveOrder("AB-123", LocalDate.now(), 2.0f, LocalDate.now(),
						LocalDate.now(), pE1, false);
				ProjectLeaveOrder pLO2 = new ProjectLeaveOrder("AB-999", LocalDate.now(), 2.0f, LocalDate.now(),
						LocalDate.now(), pE2, false);
				projectLeaveOrderRepo.save(pLO1);
				projectLeaveOrderRepo.save(pLO2);

                SBLeaveCalculation sBLC1 = new SBLeaveCalculation(20.0f, 20.0f, sBE1, false);
                SBLeaveCalculation sBLC2 = new SBLeaveCalculation(20.0f, 20.0f, sBE2, false);
                SBLeaveCalculation sBLC3 = new SBLeaveCalculation(20.0f, 20.0f, sBE3, false);
                SBLeaveCalculation sBLC4 = new SBLeaveCalculation(20.0f, 20.0f, sBE4, false);
                SBLeaveCalculation sBLC5 = new SBLeaveCalculation(20.0f, 20.0f, sBE5, false);
                SBLeaveCalculation sBLC6 = new SBLeaveCalculation(20.0f, 20.0f, sBE6, false);
                SBLeaveCalculation sBLC7 = new SBLeaveCalculation(20.0f, 20.0f, sBE7, false);
                sBLeaveCalculationRepo.save(sBLC1);
                sBLeaveCalculationRepo.save(sBLC2);
                sBLeaveCalculationRepo.save(sBLC3);
                sBLeaveCalculationRepo.save(sBLC4);
                sBLeaveCalculationRepo.save(sBLC5);
                sBLeaveCalculationRepo.save(sBLC6);
                sBLeaveCalculationRepo.save(sBLC7);

                SBLeaveOrder sBLO1 = new SBLeaveOrder("AC-123", LocalDate.now(), 2.0f, LocalDate.now(),
                        LocalDate.now(), sBE1, false);
                SBLeaveOrder sBLO2 = new SBLeaveOrder("AC-323", LocalDate.now(), 2.0f, LocalDate.now(),
                        LocalDate.now(), sBE2, false);
                sBLeaveOrderRepo.save(sBLO1);
                sBLeaveOrderRepo.save(sBLO2);

//              SBLeaveApplicationApproval sBLAppA1 = new SBLeaveApplicationApproval(LocalDate.now(), false, e1,
//              lApp1, sBE1);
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

                MyUser u1 = new MyUser("karina", encoder.encode("password"), auth1, e1);
                MyUser u2 = new MyUser("viktorija", encoder.encode("password"), auth4, e2);
                MyUser u3 = new MyUser("guna", encoder.encode("password"), auth2, e3);
                MyUser u4 = new MyUser("anna", encoder.encode("password"), auth1, e4);
                MyUser u5 = new MyUser("ieva", encoder.encode("password"), auth3, e5);
                MyUser u6 = new MyUser("vairis", encoder.encode("password"), auth3, e6);
                MyUser u7 = new MyUser("marcis", encoder.encode("password"), auth3, e7);
                MyUser u8 = new MyUser("baiba", encoder.encode("password"), auth1, e8);
                MyUser u9 = new MyUser("janis", encoder.encode("password"), auth1, e9);
                MyUser u10 = new MyUser("kaspars", encoder.encode("password"), auth1, e10);
                userRepo.save(u1);
                userRepo.save(u2);
                userRepo.save(u3);
                userRepo.save(u4);
                userRepo.save(u5);
                userRepo.save(u6);
                userRepo.save(u7);
                userRepo.save(u8);
                userRepo.save(u9);
                userRepo.save(u10);


                AccountantCalendarDay day1 = new AccountantCalendarDay(LocalDate.of(2026, 1, 1), CalendarDayType.FREE
                        , "Jaungada diena");
                AccountantCalendarDay day2 = new AccountantCalendarDay(LocalDate.of(2026, 1, 2), CalendarDayType.FREE
                        , "Valsts un pašvaldības iestādes nestrādā");
                AccountantCalendarDay day3 = new AccountantCalendarDay(LocalDate.of(2026, 1, 17),
                        CalendarDayType.WORKING, "Valsts un pašvaldības iestādes pārceļ darba dienu no 02.01.2026");
                AccountantCalendarDay day4 = new AccountantCalendarDay(LocalDate.of(2026, 4, 3), CalendarDayType.FREE
                        , "Lielā piektdiena");
                AccountantCalendarDay day5 = new AccountantCalendarDay(LocalDate.of(2026, 4, 5), CalendarDayType.FREE
                        , "Pirmās Lieldienas");
                AccountantCalendarDay day6 = new AccountantCalendarDay(LocalDate.of(2026, 4, 6), CalendarDayType.FREE
                        , "Otrās Lieldienas");
                AccountantCalendarDay day7 = new AccountantCalendarDay(LocalDate.of(2026, 5, 1), CalendarDayType.FREE
                        , "Darba svētki, Latvijas Republikas Satversmes sapulces sasaukšanas diena");
                AccountantCalendarDay day8 = new AccountantCalendarDay(LocalDate.of(2026, 5, 4), CalendarDayType.FREE
                        , "Latvijas Republikas Neatkarības deklarācijas pasludināšanas diena");
                AccountantCalendarDay day9 = new AccountantCalendarDay(LocalDate.of(2026, 5, 24),
                        CalendarDayType.FREE, "Vasarsvētki");
                AccountantCalendarDay day10 = new AccountantCalendarDay(LocalDate.of(2026, 6, 23),
                        CalendarDayType.FREE, "Līgo diena");
                AccountantCalendarDay day11 = new AccountantCalendarDay(LocalDate.of(2026, 6, 24),
                        CalendarDayType.FREE, "Jāņu diena");
                AccountantCalendarDay day12 = new AccountantCalendarDay(LocalDate.of(2026, 6, 27),
                        CalendarDayType.WORKING, "Valsts un pašvaldības iestādes pārceļ darba dienu no 22.06.2026");
                AccountantCalendarDay day13 = new AccountantCalendarDay(LocalDate.of(2026, 11, 18),
                        CalendarDayType.FREE, "Latvijas Republikas proklamēšanas diena");
                AccountantCalendarDay day14 = new AccountantCalendarDay(LocalDate.of(2026, 12, 24),
                        CalendarDayType.FREE, "Ziemassvētku vakars");
                AccountantCalendarDay day15 = new AccountantCalendarDay(LocalDate.of(2026, 12, 25),
                        CalendarDayType.FREE, "Pirmie Ziemassvētki");
                AccountantCalendarDay day16 = new AccountantCalendarDay(LocalDate.of(2026, 12, 26),
                        CalendarDayType.FREE, "Otrie Ziemassvētki");
                AccountantCalendarDay day17 = new AccountantCalendarDay(LocalDate.of(2026, 12, 31),
                        CalendarDayType.FREE, "Vecgada diena");
                calendarDayRepo.save(day1);
                calendarDayRepo.save(day2);
                calendarDayRepo.save(day3);
                calendarDayRepo.save(day4);
                calendarDayRepo.save(day5);
                calendarDayRepo.save(day6);
                calendarDayRepo.save(day7);
                calendarDayRepo.save(day8);
                calendarDayRepo.save(day9);
                calendarDayRepo.save(day10);
                calendarDayRepo.save(day11);
                calendarDayRepo.save(day12);
                calendarDayRepo.save(day13);
                calendarDayRepo.save(day14);
                calendarDayRepo.save(day15);
                calendarDayRepo.save(day16);
                calendarDayRepo.save(day17);
            }
        };
    }

}
