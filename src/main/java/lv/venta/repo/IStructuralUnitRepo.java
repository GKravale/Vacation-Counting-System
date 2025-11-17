package lv.venta.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.StructuralUnit;

public interface IStructuralUnitRepo extends JpaRepository<StructuralUnit, Integer>{

}
