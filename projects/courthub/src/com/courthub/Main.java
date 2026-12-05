package com.courthub;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // === D4：创建场地与用户对象（构造器重载与 static 自增 id） ===
        Court c1 = new Court("羽毛球1号", CourtType.BADMINTON);         // 走 2 参，默认 8-22 点
        Court c2 = new Court("篮球场A", CourtType.BASKETBALL, 9, 21); // 走 4 参，9-21 点
        Court c3 = new Court("足球场A",CourtType.FOOTBALL);
        Court c4 = new Court("网球场B",CourtType.TENNIS,9,21);
        Court c5 = new Court("乒乓球2号",CourtType.TABLE_TENNIS);

        User u1 = new User("2024001", "紫涵");
        User u2 = new User("2024002","荔枝");
        User u3 = new User("2024003","Max");

        // === D5：TimeSlot、计价策略多态与 Person 继承 ===
        TimeSlot t1 = new TimeSlot("2026-11-28",17,19);

        PriceCalculator p1 = new PriceCalculator();

        // 打印 5 个场地与 3 个用户基本信息
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
        System.out.println(c5);
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u3);

        // Lab0-2 内存引用验证：d 与 c1 指向堆中同一个对象
        Court d = c1;
        d.setName("新羽毛球馆");
        System.out.println("c1.getName() = " + c1.getName());
        System.out.println(c1 == d);

        // 多态计价与角色验证
        System.out.println("学生价：" + p1.calculate(new StudentPricing(), t1));
        System.out.println("校外价：" + p1.calculate(new OutsiderPricing(), t1));
        System.out.println("高峰价：" + p1.calculate(new PeakPricing(), t1));
        System.out.println("u1 角色：" + u1.getRole());

        // === D6 上半段：ArrayList 遍历与 TimeSlot 冲突边界检查 ===
        ArrayList<Court> courts = new ArrayList<>();
        courts.add(c1);
        courts.add(c2);
        for (Court c : courts) {
            System.out.println(c);
        }
        System.out.println(t1.conflictsWith(new TimeSlot("2026-11-28", 19, 21))); // [17,19) 与 [19,21) 相邻不冲突 -> false
        System.out.println(t1.conflictsWith(new TimeSlot("2026-11-28", 18, 20))); // [17,19) 与 [18,20) 重叠冲突 -> true

        // === D6 下半段：BookingService v0.1 六大验收场景 ===
        BookingService service = new BookingService();
        service.addCourt(c1);
        service.addCourt(c2);

        // 场景 1：正常预约
        Booking b1 = service.createBooking(
                c1.getId(), u1, new TimeSlot("2026-12-05", 14, 16), new StudentPricing());
        System.out.println("场景1 正常预约：" + b1);

        // 场景 2：场地冲突（同场地同日重叠时段被拒）
        try {
            service.createBooking(
                    c1.getId(), u2, new TimeSlot("2026-12-05", 15, 17), new OutsiderPricing());
        } catch (BookingException e) {
            System.out.println("场景2 场地冲突拦截：" + e.getMessage());
        }

        // 场景 3：用户冲突（同用户同日重叠时段约另一场地被拒）
        try {
            service.createBooking(
                    c2.getId(), u1, new TimeSlot("2026-12-05", 15, 17), new StudentPricing());
        } catch (BookingException e) {
            System.out.println("场景3 用户冲突拦截：" + e.getMessage());
        }
        // 场景 4：取消后可再约
        service.cancelBooking(b1.getId());
        Booking b2 = service.createBooking(
                c1.getId(), u2, new TimeSlot("2026-12-05", 14, 16), new OutsiderPricing());
        System.out.println("场景4 取消后可再约：" + b2);

        // 场景 5：超开放时间 & 非法时段被拒
        try {
            service.createBooking(
                    c1.getId(), u2, new TimeSlot("2026-12-05", 7, 10), new StudentPricing());
        } catch (BookingException e) {
            System.out.println("场景5 超开放时间拦截：" + e.getMessage());
        }
        try {
            service.createBooking(
                    c1.getId(), u2, new TimeSlot("2026-12-05", 16, 14), new StudentPricing());
        } catch (BookingException e) {
            System.out.println("场景5 非法时段拦截：" + e.getMessage());
        }

        // 场景 6：查看我的预约
        System.out.println("场景6 紫涵的预约：" + service.listBookingsByUser("2024001"));
        System.out.println("场景6 荔枝的预约：" + service.listBookingsByUser("2024002"));
    }
}