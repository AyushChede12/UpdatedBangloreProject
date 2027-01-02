
package com.society.application.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.society.application.model.*;
import com.society.application.service.PolicyService;

@RestController
@RequestMapping("/api/policies")
@CrossOrigin
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    // =====================================
    // DAILY DEPOSIT
    // =====================================

    @PostMapping("/saveDD")
    public ResponseEntity<?> saveDD(@RequestBody DailyDeposite dd) {
        return ResponseEntity.ok(policyService.saveDD(dd));
    }

    @GetMapping("/saveDD")
    public ResponseEntity<List<DailyDeposite>> getAllDD() {
        return ResponseEntity.ok(policyService.getAllDD());
    }

    @PutMapping("/saveDD/{id}")
    public ResponseEntity<?> updateDD(
            @PathVariable Long id,
            @RequestBody DailyDeposite dd) {

        return ResponseEntity.ok(policyService.updateDD(id, dd));
    }

    @DeleteMapping("/saveDD/{id}")
    public ResponseEntity<?> deleteDD(@PathVariable Long id) {

        policyService.deleteDD(id);

        return ResponseEntity.ok("Daily Deposit deleted successfully");
    }

    // =====================================
    // RECURRING DEPOSIT
    // =====================================

    @PostMapping("/saveRD")
    public ResponseEntity<?> saveRD(@RequestBody RecurringDeposit rd) {
        return ResponseEntity.ok(policyService.saveRD(rd));
    }

    @GetMapping("/saveRD")
    public ResponseEntity<List<RecurringDeposit>> getAllRD() {
        return ResponseEntity.ok(policyService.getAllRD());
    }

    @PutMapping("/saveRD/{id}")
    public ResponseEntity<?> updateRD(
            @PathVariable Long id,
            @RequestBody RecurringDeposit rd) {

        return ResponseEntity.ok(policyService.updateRD(id, rd));
    }

    @DeleteMapping("/saveRD/{id}")
    public ResponseEntity<?> deleteRD(@PathVariable Long id) {

        policyService.deleteRD(id);

        return ResponseEntity.ok("Recurring Deposit deleted successfully");
    }

    // =====================================
    // FIXED DEPOSIT
    // =====================================

    @PostMapping("/saveFD")
    public ResponseEntity<?> saveFD(@RequestBody FixedDeposit fd) {
        return ResponseEntity.ok(policyService.saveFD(fd));
    }

    @GetMapping("/saveFD")
    public ResponseEntity<List<FixedDeposit>> getAllFD() {
        return ResponseEntity.ok(policyService.getAllFD());
    }

    @PutMapping("/saveFD/{id}")
    public ResponseEntity<?> updateFD(
            @PathVariable Long id,
            @RequestBody FixedDeposit fd) {

        return ResponseEntity.ok(policyService.updateFD(id, fd));
    }

    @DeleteMapping("/saveFD/{id}")
    public ResponseEntity<?> deleteFD(@PathVariable Long id) {

        policyService.deleteFD(id);

        return ResponseEntity.ok("Fixed Deposit deleted successfully");
    }

    // =====================================
    // MONTHLY INCOME SCHEME
    // =====================================

    @PostMapping("/saveMISD")
    public ResponseEntity<?> saveMISD(@RequestBody MISDeposit misd) {
        return ResponseEntity.ok(policyService.saveMISD(misd));
    }

    @GetMapping("/saveMISD")
    public ResponseEntity<List<MISDeposit>> getAllMISD() {
        return ResponseEntity.ok(policyService.getAllMISD());
    }

    @PutMapping("/saveMISD/{id}")
    public ResponseEntity<?> updateMISD(
            @PathVariable Long id,
            @RequestBody MISDeposit misd) {

        return ResponseEntity.ok(policyService.updateMISD(id, misd));
    }

    @DeleteMapping("/saveMISD/{id}")
    public ResponseEntity<?> deleteMISD(@PathVariable Long id) {

        policyService.deleteMISD(id);

        return ResponseEntity.ok("MIS Deposit deleted successfully");
    }

    // =====================================
    // FETCH CLIENT DETAILS BY CUSTOMER ID
    // =====================================

    @GetMapping("/getClientByCustomerId/{customerId}")
    public ResponseEntity<?> getClientByCustomerId(
            @PathVariable String customerId) {

        ClientMaster client =
                policyService.getClientByCustomerId(customerId);

        if (client == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(client);
    }

    // =====================================
    // ADD INVESTMENT / MANAGE POLICY
    // =====================================

    // SAVE POLICY
    @PostMapping(value = "/saveInvestment",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> saveInvestment(

            @ModelAttribute AddInvestment investment,

            @RequestParam(value = "filetag", required = false)
            MultipartFile photo,

            @RequestParam(value = "secondfiletag", required = false)
            MultipartFile signature,

            @RequestParam(value = "cSPName", required = false)
            String cspname) throws IOException {

        // Selected member ki details fetch karo
        ClientMaster client = policyService.getClientByCustomerId(
                investment.getSearchMemberCode());

        String projectPath = System.getProperty("user.dir");

        // =====================================
        // PHOTO SAVE
        // =====================================

        if (photo != null && !photo.isEmpty()) {

            // New photo upload hui hai
            investment.setPhoto(photo.getBytes());

        } else if (client != null
                && client.getPhoto() != null
                && !client.getPhoto().isEmpty()) {

            // New photo nahi hai toh existing photo lo
            File photoFile = new File(
                    projectPath + "/uploads/photos/" + client.getPhoto());

            if (photoFile.exists()) {

                byte[] photoBytes =
                        Files.readAllBytes(photoFile.toPath());

                investment.setPhoto(photoBytes);

            } else {
                System.out.println("Existing photo not found: "
                        + photoFile.getAbsolutePath());
            }
        }

        // =====================================
        // SIGNATURE SAVE
        // =====================================

        if (signature != null && !signature.isEmpty()) {

            // New signature upload hui hai
            investment.setSignature(signature.getBytes());

        } else if (client != null
                && client.getSignature() != null
                && !client.getSignature().isEmpty()) {

            // New signature nahi hai toh existing signature lo
            File signatureFile = new File(
                    projectPath + "/uploads/signature/"
                            + client.getSignature());

            if (signatureFile.exists()) {

                byte[] signatureBytes =
                        Files.readAllBytes(signatureFile.toPath());

                investment.setSignature(signatureBytes);

            } else {
                System.out.println("Existing signature not found: "
                        + signatureFile.getAbsolutePath());
            }
        }

        // Branch name save karo
        if (cspname != null) {
            investment.setCspname(cspname);
        }

        // Policy save karo
        return ResponseEntity.ok(
                policyService.saveInvestment(investment));
    }

    // =====================================
    // GET ALL POLICIES
    // =====================================

    @GetMapping("/getAllInvestments")
    public ResponseEntity<List<AddInvestment>> getAllInvestments() {

        return ResponseEntity.ok(
                policyService.getAllInvestments());
    }

    // =====================================
    // GET POLICY BY ID
    // =====================================

    @GetMapping("/getInvestment/{id}")
    public ResponseEntity<?> getInvestmentById(@PathVariable int id) {

        AddInvestment investment =
                policyService.getInvestmentById(id);

        if (investment == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(investment);
    }

    // =====================================
    // UPDATE POLICY
    // =====================================

    @PutMapping(value = "/updateInvestment/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateInvestment(

            @PathVariable int id,

            @ModelAttribute AddInvestment investment,

            @RequestParam(value = "filetag", required = false)
            MultipartFile photo,

            @RequestParam(value = "secondfiletag", required = false)
            MultipartFile signature,

            @RequestParam(value = "cSPName", required = false)
            String cspname) throws IOException {

        AddInvestment oldInvestment =
                policyService.getInvestmentById(id);

        if (oldInvestment == null) {
            return ResponseEntity.notFound().build();
        }

        investment.setId(id);

        // New photo hai toh new photo save karo
        if (photo != null && !photo.isEmpty()) {
            investment.setPhoto(photo.getBytes());
        } else {
            investment.setPhoto(oldInvestment.getPhoto());
        }

        // New signature hai toh new signature save karo
        if (signature != null && !signature.isEmpty()) {
            investment.setSignature(signature.getBytes());
        } else {
            investment.setSignature(oldInvestment.getSignature());
        }

        if (cspname != null) {
            investment.setCspname(cspname);
        }

        return ResponseEntity.ok(
                policyService.updateInvestment(id, investment));
    }

    // =====================================
    // DELETE POLICY
    // =====================================

    @DeleteMapping("/deleteInvestment/{id}")
    public ResponseEntity<?> deleteInvestment(@PathVariable int id) {

        AddInvestment investment =
                policyService.getInvestmentById(id);

        if (investment == null) {
            return ResponseEntity.notFound().build();
        }

        policyService.deleteInvestment(id);

        return ResponseEntity.ok("Policy deleted successfully");
    }

    // =====================================
    // FETCH ALL CLIENTS
    // =====================================

    @GetMapping("/getAllClients")
    public ResponseEntity<List<ClientMaster>> getAllClients() {
        return ResponseEntity.ok(policyService.getAllClients());
    }

    // =====================================
    // FETCH RD PLANS
    // =====================================

    @GetMapping("/getRDPlans")
    public ResponseEntity<List<RecurringDeposit>> getRDPlans() {
        return ResponseEntity.ok(policyService.getAllRDPlans());
    }

    // =====================================
    // FETCH MISD PLANS
    // =====================================

    @GetMapping("/getMISDPlans")
    public ResponseEntity<List<MISDeposit>> getMISDPlans() {
        return ResponseEntity.ok(policyService.getAllMISDPlans());
    }

    // =====================================
    // FETCH FD PLANS
    // =====================================

    @GetMapping("/getFDPlans")
    public ResponseEntity<List<FixedDeposit>> getFDPlans() {
        return ResponseEntity.ok(policyService.getAllFDPlans());
    }

    // =====================================
    // FETCH DD PLANS
    // =====================================

    @GetMapping("/getDDPlans")
    public ResponseEntity<List<DailyDeposite>> getDDPlans() {
        return ResponseEntity.ok(policyService.getAllDDPlans());
    }

    // =====================================
    // FETCH CLIENT PHOTO AND SIGNATURE
    // =====================================


@GetMapping("/getClientImage/{type}/{fileName:.+}")
public ResponseEntity<byte[]> getClientImage(
        @PathVariable String type,
        @PathVariable String fileName) throws IOException {

    // Get project path
    String projectPath = System.getProperty("user.dir");

    // Both photo and signature are in same upload folder
    File file = new File(
            projectPath,
            "src/main/webapp/upload/" + fileName
    );

    System.out.println("Image Type: " + type);
    System.out.println("Requested File: " + fileName);
    System.out.println("Full Path: " + file.getAbsolutePath());
    System.out.println("Exists: " + file.exists());

    // Check image type
    if (!"photo".equals(type) && !"signature".equals(type)) {
        return ResponseEntity.badRequest().build();
    }

    // Check file exists
    if (!file.exists()) {
        return ResponseEntity.notFound().build();
    }

    // Read image
    byte[] image = Files.readAllBytes(file.toPath());

    // Detect image format
    String contentType = Files.probeContentType(file.toPath());

    if (contentType == null) {
        contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
    }

    return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(contentType))
            .body(image);
}


}
