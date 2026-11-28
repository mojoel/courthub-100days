package com.courthub;

public interface PricingStrategy {
    double calculatePrice(TimeSlot slot);
}
