package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AddRelation;

@Repository
public interface AddRelationRepo extends JpaRepository<AddRelation, Long> {

}
