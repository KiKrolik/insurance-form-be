package com.example.kikrolik.springapi1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@RequestMapping("/api/v1")
@RestController
public class InsuranceController {
    private final InsuranceCalculatorService insuranceCalculatorService;

    @Autowired
    public InsuranceController(InsuranceCalculatorService insuranceCalculatorService) {
        this.insuranceCalculatorService = insuranceCalculatorService;
    }

    @PostMapping("/insurance/estimate")
    public ResponseEntity<SuccessResponse> calculateEstimate(@RequestBody InsuranceRequest requestBody) {

        String type = requestBody.getType();
        double coverageAmount = requestBody.getCoverageAmount();
        String startDate = requestBody.getStartDate();
        int policyDuration = requestBody.getPolicyDuration();

        if (!type.equalsIgnoreCase("auto") &&
            !type.equalsIgnoreCase("health") &&
            !type.equalsIgnoreCase("life") &&
            !type.equalsIgnoreCase("home")) {
            throw new IllegalArgumentException("Type must be one of: auto, health, life, home.");
        }

        if (coverageAmount < 1000) {
            throw new IllegalArgumentException("Coverage amount must be at least 1000.");
        }

        if (policyDuration < 1) {
            throw new IllegalArgumentException("Policy duration must be at least 1 year.");
        }

        LocalDate start;
        try {
            start = LocalDate.parse(startDate);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid start date format. Use YYYY-MM-DD.");
        }

        if (!start.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Start date must be from tomorrow onwards.");
        }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Number estimateInsurance = insuranceCalculatorService.calculateWithDiscounts(type, coverageAmount, start, policyDuration);

        String message = "Insurance calculated!";

        SuccessResponse response = new SuccessResponse(HttpStatus.OK.value(), message, estimateInsurance);
        return ResponseEntity.ok(response);
    }
}

class InsuranceRequest {
    private String type;
    private double coverageAmount;
    private String startDate;
    private int policyDuration;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    public void setCoverageAmount(double coverageAmount) {
        this.coverageAmount = coverageAmount;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public int getPolicyDuration() {
        return policyDuration;
    }

    public void setPolicyDuration(int policyDuration) {
        this.policyDuration = policyDuration;
    }
}