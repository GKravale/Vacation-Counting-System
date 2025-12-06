package lv.venta.repo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Project;

public interface IProjectRepo extends JpaRepository<Project, Integer>{

	ArrayList<Project> findByDeletedFalse();

}
