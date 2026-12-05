package com.courthub;

public class Booking {
    private static int nextId = 1;
    private int id;
    private Court court;
    private User user;
    private TimeSlot slot;
    private BookingStatus status;
    private double price;
    public Booking(Court court, User user, TimeSlot slot, double price){
        this.id = nextId++;
        this.status = BookingStatus.BOOKED;
        this.court = court;
        this.user = user;
        this.slot = slot;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public Court getCourt() {
        return court;
    }

    public User getUser() {
        return user;
    }

    public TimeSlot getSlot() {
        return slot;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public void cancel(){
        if (this.status == BookingStatus.CANCELLED) {
            throw new BookingException("该预约已取消，不能重复取消");
        }
        else  {
            this.status = BookingStatus.CANCELLED;
        }
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", court=" + court.getName() +
                ", user=" + user.getName() +
                ", slot=" + slot +
                ", status=" + status +
                ", price=" + price +
                '}';
    }
}
