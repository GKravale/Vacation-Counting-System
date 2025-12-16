package lv.venta.repo;

import lv.venta.model.SBLeaveOrder;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ISBLeaveOrderRepo extends JpaRepository<SBLeaveOrder, Integer> {
    boolean existsByOrderNr(String orderNr);
    
    ArrayList<SBLeaveOrder> findByDeletedFalse();
}
