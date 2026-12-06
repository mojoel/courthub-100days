// 高峰计价规则：18:00-22:00 按1.5倍计费（main分支）
package com.courthub;

public class PeakPricing implements PricingStrategy {
    @Override
    public double calculatePrice(TimeSlot slot) {
        double total = 0;
        for(int h = slot.getStartHour(); h < slot.getEndHour(); h++) {
            if(h >= 18){
                total += 45;
            }
            else{
                total += 30;
            }
        }
        return total;
    }
}
