package com.society.application.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.society.application.model.AddFinancialConsultant;

@Repository
public interface AddFinancialConsultantRepo extends JpaRepository<AddFinancialConsultant, Long> {
	@Query("Select coalesce(max(id),0) from AddFinancialConsultant")
	long getMaxId();

	AddFinancialConsultant findByFinancialCodeIgnoreCase(String financialCode);
}