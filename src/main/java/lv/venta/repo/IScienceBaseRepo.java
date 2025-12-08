package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ScienceBase;

public interface IScienceBaseRepo extends JpaRepository<ScienceBase, Integer>{

	ArrayList<ScienceBase> findByDeletedFalse();

}
