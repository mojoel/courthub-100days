package com.courthub;

public class TimeSlot {
    private String date;
    private int startHour;
    private int endHour;
    public TimeSlot(String date, int startHour, int endHour) {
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
    @Override
    public String toString() {
        return "TimeSlot{" +
                "date='" + date + '\'' +
                ", startHour=" + startHour +
                ", endHour=" + endHour +
                '}';
    }
}
