package com.courthub;

public class BookingServiceCheck {
    public static void main(String[] args) {
        int pass = 0;
        int total = 8;

        // 用例 1：正常预约与计价
        try {
            BookingService svc = new BookingService();
            Court c1 = new Court("羽毛球1号", CourtType.BADMINTON);
            svc.addCourt(c1);
            User u1 = new User("2024001", "紫涵");
            Booking b = svc.createBooking(c1.getId(), u1, new TimeSlot("2026-12-06", 8, 10), new StudentPricing());
            if (b.getStatus() == BookingStatus.BOOKED && b.getPrice() == 0.0) {
                System.out.println("PASS 用例1: 正常预约与计价");
                pass++;
            } else {
                System.out.println("FAIL 用例1: 状态或价格不符");
            }
        } catch (Exception e) {
            System.out.println("FAIL 用例1: " + e.getMessage());
        }

        // 用例 2：相邻时段 [8,10) 与 [10,12) 不冲突
        try {
            BookingService svc = new BookingService();
            Court c1 = new Court("羽毛球1号", CourtType.BADMINTON);
            svc.addCourt(c1);
            User u1 = new User("2024001", "紫涵");
            User u2 = new User("2024002", "荔枝");
            svc.createBooking(c1.getId(), u1, new TimeSlot("2026-12-06", 8, 10), new StudentPricing());
            Booking b2 = svc.createBooking(c1.getId(), u2, new TimeSlot("2026-12-06", 10, 12), new StudentPricing());
            if (b2 != null && b2.getStatus() == BookingStatus.BOOKED) {
                System.out.println("PASS 用例2: 相邻时段不冲突");
                pass++;
            } else {
                System.out.println("FAIL 用例2: 相邻时段状态异常");
            }
        } catch (Exception e) {
            System.out.println("FAIL 用例2: " + e.getMessage());
        }

        // 用例 3：同场地重叠冲突（只把预期抛异常的那一步放进 try）
        BookingService svc3 = new BookingService();
        Court c3 = new Court("羽毛球1号", CourtType.BADMINTON);
        svc3.addCourt(c3);
        User u3a = new User("2024001", "紫涵");
        User u3b = new User("2024002", "荔枝");
        svc3.createBooking(c3.getId(), u3a, new TimeSlot("2026-12-06", 8, 10), new StudentPricing());
        try {
            svc3.createBooking(c3.getId(), u3b, new TimeSlot("2026-12-06", 9, 11), new StudentPricing());
            System.out.println("FAIL 用例3: 冲突未被拦截");
        } catch (BookingException e) {
            System.out.println("PASS 用例3: " + e.getMessage());
            pass++;
        }

        // 用例 4：同用户跨场地重叠冲突
        BookingService svc4 = new BookingService();
        Court c4a = new Court("羽毛球1号", CourtType.BADMINTON);
        Court c4b = new Court("足球场A号", CourtType.FOOTBALL);
        svc4.addCourt(c4a);
        svc4.addCourt(c4b);
        User u4 = new User("2024001", "紫涵");
        svc4.createBooking(c4a.getId(), u4, new TimeSlot("2026-12-06", 8, 10), new StudentPricing());
        try {
            svc4.createBooking(c4b.getId(), u4, new TimeSlot("2026-12-06", 9, 11), new StudentPricing());
            System.out.println("FAIL 用例4: 同用户冲突未被拦截");
        } catch (BookingException e) {
            System.out.println("PASS 用例4: " + e.getMessage());
            pass++;
        }

        // 用例 5：取消后释放可重约（OutsiderPricing 2小时应为 60.0 元）
        try {
            BookingService svc = new BookingService();
            Court c1 = new Court("羽毛球1号", CourtType.BADMINTON);
            svc.addCourt(c1);
            User u1 = new User("2024001", "紫涵");
            Booking b1 = svc.createBooking(c1.getId(), u1, new TimeSlot("2026-12-06", 8, 10), new StudentPricing());
            svc.cancelBooking(b1.getId());
            Booking b2 = svc.createBooking(c1.getId(), u1, new TimeSlot("2026-12-06", 8, 10), new OutsiderPricing());
            if (b2.getStatus() == BookingStatus.BOOKED && b2.getPrice() == 60.0) {
                System.out.println("PASS 用例5: 取消后重约成功且计价正确");
                pass++;
            } else {
                System.out.println("FAIL 用例5: 状态或价格不对，price=" + b2.getPrice());
            }
        } catch (Exception e) {
            System.out.println("FAIL 用例5: " + e.getMessage());
        }

        // 用例 6：重复取消被拒
        BookingService svc6 = new BookingService();
        Court c6 = new Court("羽毛球1号", CourtType.BADMINTON);
        svc6.addCourt(c6);
        User u6 = new User("2024001", "紫涵");
        Booking b6 = svc6.createBooking(c6.getId(), u6, new TimeSlot("2026-12-06", 8, 10), new StudentPricing());
        svc6.cancelBooking(b6.getId());
        try {
            svc6.cancelBooking(b6.getId());
            System.out.println("FAIL 用例6: 重复取消未被拦截");
        } catch (BookingException e) {
            System.out.println("PASS 用例6: " + e.getMessage());
            pass++;
        }

        // 用例 7：超出开放时间被拒
        BookingService svc7 = new BookingService();
        Court c7 = new Court("羽毛球1号", CourtType.BADMINTON);
        svc7.addCourt(c7);
        User u7 = new User("2024001", "紫涵");
        try {
            svc7.createBooking(c7.getId(), u7, new TimeSlot("2026-12-06", 7, 10), new StudentPricing());
            System.out.println("FAIL 用例7: 超开放时间未被拦截");
        } catch (BookingException e) {
            System.out.println("PASS 用例7: " + e.getMessage());
            pass++;
        }

        // 用例 8：listCourts() 防御性拷贝验证
        try {
            BookingService svc = new BookingService();
            Court c1 = new Court("羽毛球1号", CourtType.BADMINTON);
            svc.addCourt(c1);
            svc.listCourts().clear();
            if (svc.listCourts().size() == 1) {
                System.out.println("PASS 用例8: 防御性拷贝有效");
                pass++;
            } else {
                System.out.println("FAIL 用例8: 内部列表被外部清空");
            }
        } catch (Exception e) {
            System.out.println("FAIL 用例8: " + e.getMessage());
        }

        System.out.println("汇总: " + pass + " / " + total + " PASS");
    }
}