package lv.venta.repo;

import lv.venta.model.SBLeaveCalculation;
import lv.venta.model.ScienceBaseElection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Optional;

public interface ISBLeaveCalculationRepo extends JpaRepository<SBLeaveCalculation, Integer> {
	boolean existsByScienceBaseElection(ScienceBaseElection scienceBaseElection);

	Optional<SBLeaveCalculation> findByScienceBaseElection_Employee_IdEmployeeAndScienceBaseElection_ScienceBase_IdScienceBase(
			int employeeId, int scienceBaseId);

	ArrayList<SBLeaveCalculation> findByDeletedFalse();

    Optional<SBLeaveCalculation> findByScienceBaseElection(ScienceBaseElection election);
}
