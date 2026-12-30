package com.society.application.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.society.application.dto.ApiResponse;
import com.society.application.service.CustomerService;

@RestController
@RequestMapping("api/approvals")
public class ApprovalsController {
	
	@Autowired CustomerService customerService;

	
	//Kunal
	@PostMapping("/approveMembers")
	public ResponseEntity<ApiResponse<Integer>> approveMembers(
	        @RequestBody Map<String, List<Long>> request) {

	    try {
	        List<Long> ids = request.get("ids");

	        if (ids == null || ids.isEmpty()) {
	            return ResponseEntity.badRequest().body(
	                    ApiResponse.error(HttpStatus.BAD_REQUEST,
	                            "Please select at least one customer to approve."));
	        }

	        int count = customerService.approveCustomers(ids);

	        return ResponseEntity.ok(
	                new ApiResponse<>(HttpStatus.OK,
	                        count + " customer(s) approved successfully.", count));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
	                ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR,
	                        "Failed to approve customer."));
	    }
	}
	

}
