package in.ashokit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByUsername(String username);
	boolean existsByUsername(String username);
	
}
