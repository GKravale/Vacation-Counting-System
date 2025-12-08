package lv.venta.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ScienceBase;

public interface IScienceBaseRepo extends JpaRepository<ScienceBase, Integer>{

	ArrayList<ScienceBase> findByDeletedFalse();

    List<ScienceBase> findByScienceBaseElections_Employee_IdEmployee(int idEmployee);
}
