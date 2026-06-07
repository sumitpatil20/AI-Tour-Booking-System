package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.ContactMessage;

@Repository
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

	List<ContactMessage> findByIsActiveTrue();

	Optional<ContactMessage> findByIdAndIsActiveTrue(Long id);
}
