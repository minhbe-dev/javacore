package video3;

import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Mời bạn nhập họ và tên: ");
        String s1 = scanner.next();
        String s2 = scanner.next();
        String s3 = scanner.next();
        System.out.println("Họ và tên của bạn là: " +s1 +" " +s2 + " " + s3);
        scanner.close();
    }
}
