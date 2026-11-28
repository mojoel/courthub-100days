package com.courthub;

public class PriceCalculator {
    public double calculate(PricingStrategy strategy, TimeSlot slot) {
        return strategy.calculatePrice(slot);
    }
}
