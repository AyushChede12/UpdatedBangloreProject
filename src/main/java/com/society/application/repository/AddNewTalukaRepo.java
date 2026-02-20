package com.society.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.society.application.model.AddNewTaluka;

@Repository
public interface AddNewTalukaRepo extends JpaRepository<AddNewTaluka, Long>
{
	   // Get distinct states
    @Query("SELECT DISTINCT t.state FROM AddNewTaluka t")
    List<String> findDistinctStates();

    // Get districts by state
    @Query("SELECT DISTINCT t.district FROM AddNewTaluka t WHERE t.state = :state")
    List<String> findDistrictByState(@Param("state") String state);

    //Get Taluka by district
    @Query("SELECT DISTINCT t.taluka FROM AddNewTaluka t WHERE t.district = :district")
    List<String> findTalukaByDistrict(@Param("district") String district);
}
