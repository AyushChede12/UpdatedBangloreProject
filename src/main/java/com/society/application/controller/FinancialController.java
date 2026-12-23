package com.society.application.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.FinancialConsultantDTO;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.service.FinancialConsultantService;

@RestController
@RequestMapping("/api/financial")
public class FinancialController {

	@Autowired
	private FinancialConsultantService service;

	// ✅ Add new consultant --- Ananta
	@PostMapping("/saveConsultant")
	public ResponseEntity<?> saveConsultant(@ModelAttribute FinancialConsultantDTO dto,
			@RequestParam(value = "aadharCard", required = false) MultipartFile photo,
			@RequestParam(value = "signature", required = false) MultipartFile signature, HttpServletRequest request)
			throws IOException {

		// 🔹 Create Entity
		AddFinancialConsultant consultant = new AddFinancialConsultant();

		// 🔹 If Edit Case

		if (dto.getId() != null) {
			consultant = service.getById(dto.getId());
			if (consultant == null) {
				return ResponseEntity.badRequest().body("Consultant not found");
			}
		} else {
			consultant = new AddFinancialConsultant();
		}

		// 🔹 Map DTO → Entity
		consultant.setJoiningDate(dto.getJoiningDate());
		consultant.setFinancialCode(dto.getFinancialCode());
		consultant.setFinancialName(dto.getFinancialName());
		consultant.setDob(dto.getDob());
		consultant.setAge(dto.getAge());
		consultant.setContactNo(dto.getContactNo());
		consultant.setBranchName(dto.getBranchName());
		consultant.setAddress(dto.getAddress());
		consultant.setDistrict(dto.getDistrict());
		consultant.setState(dto.getState());
		consultant.setPinCode(dto.getPinCode());
		consultant.setProfession(dto.getProfession());
		consultant.setAcademicBackground(dto.getAcademicBackground());
		consultant.setPosition(dto.getPosition());
		consultant.setReferenceCode(dto.getReferenceCode());
		consultant.setReferenceName(dto.getReferenceName());
		consultant.setFeesIfAny(dto.getFeesIfAny());
		consultant.setModeOfPayment(dto.getModeOfPayment());
		consultant.setFinancialStatus(dto.getFinancialStatus());
		consultant.setSmsSend(dto.getSmsSend());
		consultant.setRemarks(dto.getRemarks());
		consultant.setFinancialStatus(Boolean.TRUE.equals(dto.getFinancialStatus()));

		consultant.setSmsSend(Boolean.TRUE.equals(dto.getSmsSend()));

		// 🔹 File Upload Directory
		String uploadDir = request.getServletContext().getRealPath("/upload/");
		File uploadFolder = new File(uploadDir);
		if (!uploadFolder.exists()) {
			uploadFolder.mkdirs();
		}

		// 🔹 Save Photo
		if (photo != null && !photo.isEmpty()) {
			String photoName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
			photo.transferTo(new File(uploadDir + File.separator + photoName));
			consultant.setPhotoPath(photoName);
		}

		// 🔹 Save Signature
		if (signature != null && !signature.isEmpty()) {
			String signName = System.currentTimeMillis() + "_" + signature.getOriginalFilename();
			signature.transferTo(new File(uploadDir + File.separator + signName));
			consultant.setSignaturePath(signName);
		}

		service.saveConsultant(consultant);

		return ResponseEntity.ok("Saved Successfully");
	}

	@GetMapping("/getAllConsultants")
	public ResponseEntity<ApiResponse<List<AddFinancialConsultant>>> getAllConsultant() {
		List<AddFinancialConsultant> consultant = service.getAllConsultant();
		ApiResponse<List<AddFinancialConsultant>> response = new ApiResponse<>(HttpStatus.OK,
				"Consultant fetched successfully", consultant);

		return ResponseEntity.ok(response);
	}

	// Get consultant by ID (Edit ) ---Ananta
	@GetMapping("/getById/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getById(id));

	}

	// Delete consultant ---Ananta
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteConsultant(@PathVariable Long id) {
		service.deleteConsultant(id);
		return ResponseEntity.ok("Deleted Successfully");
	}

	// Get by financial code----Ananta

	@PostMapping("/getByFinancialCode")
	public ResponseEntity<ApiResponse<AddFinancialConsultant>> getByMyFinancialCode(
			@RequestBody AddFinancialConsultant addfinancialconsultant) {
		AddFinancialConsultant consultant = service.getByFinancialCode(addfinancialconsultant);
		/* System.out.println("Data : "+consultant); */

		ApiResponse<AddFinancialConsultant> response = new ApiResponse<>(HttpStatus.OK,
				"Consultant fetched successfully", consultant);

		return ResponseEntity.ok(response);
	}

	@PostMapping("/updateThroughSelectedCode")
	public ResponseEntity<?> updateThroughSelectedCode(

			@RequestParam String financialCode, @RequestParam String branchName, @RequestParam String newPosition,

			@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate promotionDate,

			@RequestParam String seniorCode, @RequestParam String seniorName, @RequestParam String seniorPosition) {

		try {

			AddFinancialConsultant updated = service.updatePromotion(financialCode, branchName, newPosition,
					promotionDate, seniorCode, seniorName, seniorPosition);

			return ResponseEntity.ok(updated);

		} catch (RuntimeException e) {

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}

}
