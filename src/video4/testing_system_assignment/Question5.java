package video4.testing_system_assignment;

public class Question5 {
    public static void main(String[] args) {
        Integer luong1 = 5000;
        float luong2 = luong1.floatValue();
        String formatLuong2 = String.format("%.2f", luong2);
        System.out.println(luong2);

        Integer salary = new Integer(5000);
        float x = salary;
        System.out.printf("%.2f", x);
    }
}
