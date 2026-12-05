package com.courthub;

import java.util.ArrayList;

public class BookingService {
    private ArrayList<Court> courts = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();
    private PriceCalculator calculator = new PriceCalculator();

    public void addCourt(Court court) {
        if (court == null) {
            throw new BookingException("场地不能为空");
        }
        courts.add(court);
    }

    public ArrayList<Court> listCourts() {
        return new ArrayList<>(courts);
    }

    public Court findCourtById(int courtId) {
        for (Court court : courts) {
            if (court.getId() == courtId) {
                return court;
            }
        }
        throw new BookingException("场地不存在：" + courtId);
    }

    public Booking createBooking(int courtId, User user, TimeSlot slot, PricingStrategy strategy) {
        if (user == null || slot == null || strategy == null) {
            throw new BookingException("预约参数不能为空");
        }
        Court court = findCourtById(courtId);
        if (slot.getStartHour() < court.getOpenHour() || slot.getEndHour() > court.getCloseHour()) {
            throw new BookingException("预约时段超出场地开放时间");
        }
        for (Booking b : bookings) {
            if (b.getStatus() != BookingStatus.BOOKED) continue;
            if (b.getCourt().getId() == courtId && b.getSlot().conflictsWith(slot)) {
                throw new BookingException("该场地该时段已被占用");
            }
            if (b.getUser().getStudentId().equals(user.getStudentId()) && b.getSlot().conflictsWith(slot)) {
                throw new BookingException("同一用户同一时段不能重复预约");
            }
        }
        double price = calculator.calculate(strategy, slot);
        Booking booking = new Booking(court, user, slot, price);
        bookings.add(booking);
        return booking;
    }

    public void cancelBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getId() == bookingId) {
                b.cancel();
                return;
            }
        }
        throw new BookingException("预约不存在，id=" + bookingId);
    }

    public ArrayList<Booking> listBookingsByUser(String studentId) {
        ArrayList<Booking> result = new ArrayList<>();
        if (studentId == null) {
            return result;
        }
        for (Booking b : bookings) {
            if (b.getUser().getStudentId().equals(studentId)) {
                result.add(b);
            }
        }
        return result;
    }
}
