package com.example.kikrolik.springapi1;

import java.time.LocalDate;

public class InsuranceCalculatorService {

  public Number calculateWithDiscounts(String type, double coverageAmount, LocalDate start, int policyDuration) {
      java.util.Map<String, Double> discountMap = new java.util.HashMap<>();
      discountMap.put("auto", 0.05);
      discountMap.put("health", 0.10);
      discountMap.put("life", 0.15);
      discountMap.put("home", 0.08);

      int startYear = start.getYear();
      int currentYear = LocalDate.now().getYear();
      int baseRate = (startYear > currentYear) ? 12 : 10;

      Double baseEstimate = baseRate * (coverageAmount / 1000) * policyDuration;

      Double discount = discountMap.get(type.toLowerCase());
      Number finalPremium = Math.round(baseEstimate * (1 - discount));

      return finalPremium;
  }
}
