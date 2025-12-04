package lv.venta.repo;

import lv.venta.model.ProjectEmployee;
import lv.venta.model.ProjectLeaveOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProjectLeaveOrderRepo extends JpaRepository<ProjectLeaveOrder, Integer> {
    boolean existsByOrderNr(String orderNr);
}
