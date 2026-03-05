package com.society.application.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.society.application.model.ClientMaster;

@Repository
public interface ClientMasterRepo extends JpaRepository<ClientMaster, Long>
{
	
	@Query("select coalesce(max(id),0) from ClientMaster")
	long getMaxId();
	
	
	
	List<ClientMaster> findDataByCustomerId(String customerId);
	
	//FETCH ALL CUSTOMERS WHO SELECTS AUTHENTICATE FOR AADHAR
	List<ClientMaster> findByAuthenticateFor(String authenticateFor);
	
	Optional<ClientMaster> findByCustomerId(String customerId);
	
	//find customer data by custmer number
	 Optional<ClientMaster> findByCustomerNo(String customerNo);
	
	//FETCH ALL CUSTOMERS BY BRANCH
	  List<ClientMaster> findByBranchName(String branchName);

	  //FETCH CUSTOMERS BY BRANCH, FROM DATE ,TO DATE
	  List<ClientMaster> findByBranchNameAndRegistrationDateBetween(
		        String branchName,String fromDate,String toDate);	  
	  
	  //FETCH ALL CUSTOMERS BY NAME,BRANCH AND CUSTOMER ID and fromDate,toDate
	  List<ClientMaster> findByCustomerIdAndCustomerNameAndBranchNameAndRegistrationDateBetween(
		        String customerId,
		        String customerName,
		        String branchName,
		        String fromDate,
		        String toDate);
}