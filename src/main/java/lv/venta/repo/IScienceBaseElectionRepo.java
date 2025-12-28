package lv.venta.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Employee;
import lv.venta.model.ScienceBaseElection;

public interface IScienceBaseElectionRepo extends JpaRepository<ScienceBaseElection, Integer>{

	ArrayList<ScienceBaseElection> findByDeletedFalse();

    List<ScienceBaseElection> findByEmployee_IdEmployee(int idEmployee);

	List<ScienceBaseElection> findByEmployee(Employee employee);
}
