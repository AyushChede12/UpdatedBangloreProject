package com.society.application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.ContraEntry;

@Repository
public interface ContraEntryRepo extends JpaRepository<ContraEntry, Integer> {
	List<ContraEntry> findAllByOrderByIdDesc();
}
