package com.society.application.controler;

import java.io.File;
import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import com.society.application.model.AddFinancialConsultant;
import com.society.application.service.FinancialConsultantService;

@RestController
@RequestMapping("/api/financial")
public class FinancialController {

    @Autowired
    private FinancialConsultantService service;

    // ✅ Add new consultant --- Ananta
    @PostMapping("/saveConsultant")
    public ResponseEntity<?> saveConsultant(
            @ModelAttribute AddFinancialConsultant consultant,
            @RequestParam("aadharCard") MultipartFile photo,
            @RequestParam("signature") MultipartFile signature,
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
    public ResponseEntity<?> getAllConsultant(){
    	return ResponseEntity.ok(service.getAllConsultant());
    }

    
    
    // ✅ Fetch financial by code with validation --- Ananta
    @GetMapping("/getByCode")
    public ResponseEntity<?> getByCode(@RequestParam String code) {

        // Empty validation
        if (code == null || code.trim().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Financial Code is required");
        }

        AddFinancialConsultant consultant = service.getByCode(code);

        // Wrong code validation
        if (consultant == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Invalid Financial Code");
        }

        return ResponseEntity.ok(consultant);
    }
}
