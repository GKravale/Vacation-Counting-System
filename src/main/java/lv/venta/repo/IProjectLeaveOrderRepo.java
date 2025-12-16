package lv.venta.repo;

import lv.venta.model.ProjectLeaveOrder;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IProjectLeaveOrderRepo extends JpaRepository<ProjectLeaveOrder, Integer> {
    boolean existsByOrderNr(String orderNr);
    
    ArrayList<ProjectLeaveOrder> findByDeletedFalse();
}
