package lv.venta.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.venta.model.Project;

public interface IProjectRepo extends JpaRepository<Project, Integer>{

}
