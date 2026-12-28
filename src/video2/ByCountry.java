package video2;

import java.util.Date;
import java.text.DateFormat;
import java.util.Locale;
public class ByCountry {
    public static void main(String[] args) {
        Date date = new Date();
        DateFormat df = DateFormat.getDateInstance(
                DateFormat.SHORT, new Locale("vi", "VN")
        );
        System.out.println(df.format(date));
    }
}
