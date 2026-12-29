package video4.testing_system_assignment;

import java.util.Scanner;

public class Question4 {
    public static float tinhThuong(int a, int b) {
        if (b == 0) {
            System.out.println("Không thể chia cho 0");
            return 0;
        } else {
            System.out.println("Kết quả là: " + a / b);
        }
        return a/b;
    }
}

