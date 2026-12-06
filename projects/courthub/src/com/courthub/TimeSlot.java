package com.courthub;

public class TimeSlot {
    private String date;
    private int startHour;
    private int endHour;
    public TimeSlot(String date, int startHour, int endHour) {
        if (date == null || date.isBlank()) {
            throw new BookingException("日期不能为空");
        }
        if(startHour < 0 || endHour > 24 || startHour >= endHour){
            throw new BookingException("时段不合法");
        }
        this.date = date;
        this.startHour = startHour;
        this.endHour = endHour;
    }
    public String getDate() {
        return date;
    }
    public int getStartHour() {
        return startHour;
    }
    public int getEndHour() {
        return endHour;
    }
    public int getHours(){
        return endHour - startHour;
    }
    public boolean conflictsWith(TimeSlot other){
        if (other == null) { return false; }
        if(this.date.equals(other.date)){
            if(this.startHour < other.endHour && this.endHour > other.startHour){
                return true;
            }
        }
        return false;
    }
    @Override
    public String toString() {
        return "TimeSlot{" +
                "date='" + date + '\'' +
                ", startHour=" + startHour +
                ", endHour=" + endHour +
                '}';
    }
}
