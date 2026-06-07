package com.tbs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.AIQuery;

@Repository
public interface AIQueryRepository extends JpaRepository<AIQuery, Long> {

}
