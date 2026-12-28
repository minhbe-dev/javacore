package video2;
import java.util.Date;

import java.text.SimpleDateFormat;
public class ByPattern {
    public static void main(String[] args) {
        Date date = new Date();;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println(sdf.format(date));
    }
}
