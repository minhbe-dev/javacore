package video3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) throws ParseException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Mời bạn nhập ngày sinh: ");
        String inPut = scanner.next();
        String pattern = "dd-MM-yy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        Date date = dateFormat.parse(inPut);
        System.out.println("Ngày sinh của bạn là: " + date);
        scanner.close();
    }
}
