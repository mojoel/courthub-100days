public class Demo {
    public static void main(String[] args) {
        Integer a = 127;
        Integer b = 127;
        Integer c = 128;
        Integer d = 128;
        System.out.println(a == b);          // 预测 1: ?
        System.out.println(c == d);          // 预测 2: ?
        System.out.println(c.equals(d));     // 预测 3: ?

        String s1 = new String("CourtHub");
        String s2 = new String("CourtHub");
        System.out.println(s1 == s2);        // 预测 4: ?
        System.out.println(s1.equals(s2));   // 预测 5: ?
    }
}
