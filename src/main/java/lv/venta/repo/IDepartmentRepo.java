package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Department;

public interface IDepartmentRepo extends JpaRepository<Department, Integer>{

	ArrayList<Department> findByDeletedFalse();

	void save(String title);

	boolean existsByTitle(String title);

	Department findByTitle(String title);

}
