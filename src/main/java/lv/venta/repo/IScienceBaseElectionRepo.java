package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.ScienceBaseElection;

public interface IScienceBaseElectionRepo extends JpaRepository<ScienceBaseElection, Integer>{

	ArrayList<ScienceBaseElection> findByDeletedFalse();

}
