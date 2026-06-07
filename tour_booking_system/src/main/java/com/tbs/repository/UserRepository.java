package com.tbs.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.User;
import com.tbs.enums.Role;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);

	boolean existsByMobile(String mobile);

	Long countByUserRole(Role role);
	
	Long countByUserRoleAndIsActiveTrue(Role role);
}
