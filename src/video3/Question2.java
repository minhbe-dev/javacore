package video3;

import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Mời bạn nhập vào 2 số thực: ");

        float x = scanner.nextFloat();
        float y = scanner.nextFloat();
        System.out.println("2 số bạn nhập là: " + x +" " + y);
        scanner.close();
    }
}
