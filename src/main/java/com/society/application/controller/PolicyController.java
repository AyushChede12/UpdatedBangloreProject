
package com.society.application.controller;

import java.awt.MediaTracker;

import java.io.IOException;
import java.util.List;


import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.boot.autoconfigure.web.servlet.MultipartAutoConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.society.application.model.*;
import com.society.application.service.PolicyService;
import com.society.application.model.ClientMaster;
@RestController
@RequestMapping("/api/policies")
@CrossOrigin
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    // =====================================
    // DAILY DEPOSIT  --chetan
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
 // RECURRING DEPOSIT --chetan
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
    // FIXED DEPOSIT -- chetan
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
    // MONTHLY INCOME SCHEME  -- chetan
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
    // ADD INVESTMENT / MANAGE POLICY
    // =====================================

    // SAVE POLICY
    @PostMapping(value = "/saveInvestment",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> saveInvestment(
            @ModelAttribute AddInvestment investment,
            @RequestParam(value = "filetag", required = false) MultipartFile photo,
            @RequestParam(value = "secondfiletag", required = false) MultipartFile signature,
            @RequestParam(value = "cSPName", required = false) String cspname)
            throws IOException {

        if (photo != null && !photo.isEmpty()) {
            investment.setPhoto(photo.getBytes());
        }

        if (signature != null && !signature.isEmpty()) {
            investment.setSignature(signature.getBytes());
        }

        if (cspname != null) {
            investment.setCspname(cspname);
        }

        return ResponseEntity.ok(
                policyService.saveInvestment(investment));
    }


    // GET ALL POLICIES
    @GetMapping("/getAllInvestments")
    public ResponseEntity<List<AddInvestment>> getAllInvestments() {

        return ResponseEntity.ok(
                policyService.getAllInvestments());
    }


    // GET POLICY BY ID
    @GetMapping("/getInvestment/{id}")
    public ResponseEntity<?> getInvestmentById(@PathVariable int id) {

        AddInvestment investment =
                policyService.getInvestmentById(id);

        if (investment == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(investment);
    }


    // UPDATE POLICY
    @PutMapping(value = "/updateInvestment/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateInvestment(
            @PathVariable int id,
            @ModelAttribute AddInvestment investment,
            @RequestParam(value = "filetag", required = false) MultipartFile photo,
            @RequestParam(value = "secondfiletag", required = false) MultipartFile signature,
            @RequestParam(value = "cSPName", required = false) String cspname)
            throws IOException {

        AddInvestment oldInvestment =
                policyService.getInvestmentById(id);

        if (oldInvestment == null) {
            return ResponseEntity.notFound().build();
        }

        investment.setId(id);

        // Keep old photo if new photo is not selected
        if (photo != null && !photo.isEmpty()) {
            investment.setPhoto(photo.getBytes());
        } else {
            investment.setPhoto(oldInvestment.getPhoto());
        }

        // Keep old signature if new signature is not selected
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


    // DELETE POLICY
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
    
 // FETCH ALL CLIENTS FOR MEMBER DROPDOWN --chetan--
    @GetMapping("/getAllClients")
    public ResponseEntity<List<ClientMaster>> getAllClients() {
        return ResponseEntity.ok(policyService.getAllClients());
    }
    @GetMapping("/getRDPlans")
    public ResponseEntity<List<RecurringDeposit>> getRDPlans() {
        return ResponseEntity.ok(policyService.getAllRDPlans());
    }

    @GetMapping("/getMISDPlans")
    public ResponseEntity<List<MISDeposit>> getMISDPlans() {
        return ResponseEntity.ok(policyService.getAllMISDPlans());
    }

    @GetMapping("/getFDPlans")
    public ResponseEntity<List<FixedDeposit>> getFDPlans() {
        return ResponseEntity.ok(policyService.getAllFDPlans());
    }

    @GetMapping("/getDDPlans")
    public ResponseEntity<List<DailyDeposite>> getDDPlans() {
        return ResponseEntity.ok(policyService.getAllDDPlans());
    }

}
    


