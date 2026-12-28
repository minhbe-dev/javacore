package video2;

import java.util.Random;

public class RandomNumber {
    public static void main(String[] args) {
        Random random = new Random();
        // Tu 0 den max value
        int x = random.nextInt();
        System.out.println(x);

        // Tu 0 den 9
        x = random.nextInt(10);
        System.out.println(x);

        // Tu 1 số này đến 1 số khác
        x = random.nextInt(20 - 10 + 1)+10;
        System.out.println(x);
    }
}
