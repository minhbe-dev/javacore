package video4.testing_system_assignment;

import java.util.Random;

public class Question2 {
    public static void main(String[] args) {
        Random random = new Random();
        int x = random.nextInt(100000);

        String y = String.format("%05d", x);
        System.out.println(y);
    }
}
