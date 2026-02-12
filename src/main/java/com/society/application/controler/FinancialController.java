package com.society.application.controler;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import com.society.application.dto.ApiResponse;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.service.FinancialConsultantService;

@RestController
@RequestMapping("/api/financial")
public class FinancialController {

	@Autowired
	private FinancialConsultantService service;

	// ✅ Add new consultant --- Ananta
	@PostMapping("/saveConsultant")
	public ResponseEntity<?> saveConsultant(@ModelAttribute AddFinancialConsultant consultant,
			@RequestParam("aadharCard") MultipartFile photo, @RequestParam("signature") MultipartFile signature,
			HttpServletRequest request) throws IOException {

		String uploadDir = request.getServletContext().getRealPath("/upload/");

		File uploadFolder = new File(uploadDir);
		if (!uploadFolder.exists()) {
			uploadFolder.mkdirs();
		}

		// Save Photo
		if (!photo.isEmpty()) {

			String photoName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();

			photo.transferTo(new File(uploadDir + File.separator + photoName));

			consultant.setPhotoPath(photoName);
		}

		// Save Signature
		if (!signature.isEmpty()) {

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

}
