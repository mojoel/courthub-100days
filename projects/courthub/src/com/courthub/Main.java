package com.courthub;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Court c1 = new Court("羽毛球1号", CourtType.BADMINTON);         // 走 2 参，默认 8-22 点
        Court c2 = new Court("篮球场A", CourtType.BASKETBALL, 9, 21); // 走 4 参，9-21 点
        Court c3 = new Court("足球场A",CourtType.FOOTBALL);
        Court c4 = new Court("网球场B",CourtType.TENNIS,9,21);
        Court c5 = new Court("乒乓球2号",CourtType.TABLE_TENNIS);

        User u1 = new User("2024001", "紫涵");
        User u2 = new User("2024002","荔枝");
        User u3 = new User("2024003","Max");

        TimeSlot t1 = new TimeSlot("2026-11-28",17,19);

        PriceCalculator p1 = new PriceCalculator();



        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
        System.out.println(c5);
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u3);
        Court d = c1;
        d.setName("新羽毛球馆");
        System.out.println("c1.getName() = " + c1.getName());
        System.out.println(c1 == d);
        System.out.println("学生价：" + p1.calculate(new StudentPricing(), t1));
        System.out.println("校外价：" + p1.calculate(new OutsiderPricing(), t1));
        System.out.println("高峰价：" + p1.calculate(new PeakPricing(), t1));
        System.out.println("u1 角色：" + u1.getRole());
        ArrayList<Court> courts = new ArrayList<>();
        courts.add(c1);
        courts.add(c2);
        for (Court c : courts) {
            System.out.println(c);
        }
        System.out.println(t1.conflictsWith(new TimeSlot("2026-11-28", 19, 21)));
        System.out.println(t1.conflictsWith(new TimeSlot("2026-11-28", 18, 20)));
    }
}