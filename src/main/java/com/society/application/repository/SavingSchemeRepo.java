package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.society.application.model.SavingScheme;

public interface SavingSchemeRepo extends JpaRepository<SavingScheme, Long>
{

}
