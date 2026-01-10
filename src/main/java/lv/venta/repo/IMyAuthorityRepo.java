package lv.venta.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import lv.venta.model.MyAuthority;

public interface IMyAuthorityRepo extends CrudRepository<MyAuthority, Integer> {

	List<MyAuthority> findByUsersUsername(String username);

}
