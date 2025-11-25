package lv.venta.repo;

import lv.venta.model.SBLeaveCalculation;
import lv.venta.model.ScienceBaseElection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISBLeaveCalculationRepo extends JpaRepository<SBLeaveCalculation, Integer> {
    boolean existsByScienceBaseElection(ScienceBaseElection scienceBaseElection);
}
