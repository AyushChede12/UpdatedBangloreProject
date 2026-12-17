package com.society.application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.JournalEntry;

@Repository
public interface JournalEntryRepo extends JpaRepository<JournalEntry, Integer> {
	List<JournalEntry> findAllByOrderByIdDesc();
}
