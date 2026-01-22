package lv.venta;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;
import org.springframework.boot.CommandLineRunner;

import lv.venta.repo.*;

class VacationCountingSystemApplicationRunnerTest {

    @Test
    void testModeLayer_runnerShouldRun() {
        VacationCountingSystemApplication app = new VacationCountingSystemApplication();

        IDepartmentRepo departmentRepo = mock(IDepartmentRepo.class);
        IEmployeeRepo employeeRepo = mock(IEmployeeRepo.class);
        IStructuralUnitRepo structuralUnitRepo = mock(IStructuralUnitRepo.class);
        IProjectRepo projectRepo = mock(IProjectRepo.class);
        IScienceBaseRepo scienceBaseRepo = mock(IScienceBaseRepo.class);
        IScienceBaseElectionRepo scienceBaseElectionRepo = mock(IScienceBaseElectionRepo.class);
        IProjectEmployeeRepo projectEmployeeRepo = mock(IProjectEmployeeRepo.class);
        ILeaveApplicationRepo leaveApplicationRepo = mock(ILeaveApplicationRepo.class);
        ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo = mock(ILeaveApplicationApprovalRepo.class);
        IProjectLeaveCalculationRepo projectLeaveCalculationRepo = mock(IProjectLeaveCalculationRepo.class);
        IProjectLeaveOrderRepo projectLeaveOrderRepo = mock(IProjectLeaveOrderRepo.class);
        ISBLeaveApplicationApprovalRepo sBLeaveApplicationApprovalRepo = mock(ISBLeaveApplicationApprovalRepo.class);
        ISBLeaveCalculationRepo sBLeaveCalculationRepo = mock(ISBLeaveCalculationRepo.class);
        ISBLeaveOrderRepo sBLeaveOrderRepo = mock(ISBLeaveOrderRepo.class);
        IMyAuthorityRepo authRepo = mock(IMyAuthorityRepo.class);
        IMyUserRepo userRepo = mock(IMyUserRepo.class);
        IAccountantCalendarDayRepo calendarDayRepo = mock(IAccountantCalendarDayRepo.class);

        CommandLineRunner runner = app.testModeLayer(
                departmentRepo, employeeRepo, structuralUnitRepo, projectRepo,
                scienceBaseRepo, scienceBaseElectionRepo, projectEmployeeRepo,
                leaveApplicationRepo, leaveApplicationApprovalRepo,
                projectLeaveCalculationRepo, projectLeaveOrderRepo,
                sBLeaveApplicationApprovalRepo, sBLeaveCalculationRepo, sBLeaveOrderRepo,
                authRepo, userRepo, calendarDayRepo
        );

        assertDoesNotThrow(() -> runner.run());
    }
}
