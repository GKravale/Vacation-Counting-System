package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.StructuralUnit;

public interface IStructuralUnitRepo extends JpaRepository<StructuralUnit, Integer>{

	boolean existsByTitle(String title);

	ArrayList<StructuralUnit> findByDeletedFalse();

}
