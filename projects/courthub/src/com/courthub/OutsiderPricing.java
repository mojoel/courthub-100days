package com.courthub;

public class OutsiderPricing implements PricingStrategy {
    @Override
    public double calculatePrice(TimeSlot slot) {
        return 30 * slot.getHours();
    }
}
