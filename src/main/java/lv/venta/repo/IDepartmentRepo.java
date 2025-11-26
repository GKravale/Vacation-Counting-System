package lv.venta.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Department;

public interface IDepartmentRepo extends JpaRepository<Department, Integer>{

	void save(String title);

	boolean existsByTitle(String title);

}
