package com.society.application.controler;

import java.io.File;
import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.society.application.model.AddFinancialConsultant;
import com.society.application.service.FinancialConsultantService;

@RestController
@RequestMapping("/api/financial")
public class FinancialController {

	@Autowired
	private FinancialConsultantService service;

	@PostMapping("/saveConsultant")
	public String saveConsultant(@ModelAttribute AddFinancialConsultant consultant,
			@RequestParam("aadharCard") MultipartFile photo, @RequestParam("signature") MultipartFile signature,
			HttpServletRequest request) throws IOException {

		// ✅ Get upload folder path
		String uploadDir = request.getServletContext().getRealPath("/upload/");


		// ✅ Save Photo
		if (!photo.isEmpty()) {

			String photoName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();

			photo.transferTo(new File(uploadDir + File.separator + photoName));

			consultant.setPhotoPath(photoName);
		}

		// ✅ Save Signature
		if (!signature.isEmpty()) {

			String signName = System.currentTimeMillis() + "_" + signature.getOriginalFilename();

			signature.transferTo(new File(uploadDir + File.separator + signName));

			consultant.setSignaturePath(signName);
		}

		service.saveConsultant(consultant);

		return "Saved Successfully";
	}
}
