package com.warehouse.smartwarehouse.service;

import com.warehouse.smartwarehouse.model.Product;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PriorityCalculator {
    public static int calculate(Product p) {
        double score = 0;
        score += (p.getDemand() * 0.6);

        if (p.getExpiryDate() != null) {
            long daysToExpiry = ChronoUnit.DAYS.between(LocalDate.now(), p.getExpiryDate());
            if (daysToExpiry <= 0) score += 50;
            else if (daysToExpiry < 3) score += 40;
            else if (daysToExpiry < 7) score += 20;
        } else {
            score += 5;
        }

        double sizeInKgL = p.getSize();
        if ("g".equalsIgnoreCase(p.getUnit()) || "ml".equalsIgnoreCase(p.getUnit())) {
            sizeInKgL /= 1000.0;
        }
        score -= (sizeInKgL * 0.05);

        return (int) Math.min(100, Math.max(0, score));
    }
}