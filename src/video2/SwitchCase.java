package video2;

public class SwitchCase {
    public static void main(String[] args) {
        int thang = 0;

        switch (thang){
            case 1:
                System.out.println("31 ngay");
                break;
            case 2:
                System.out.println("28 hoac 29 ngay");
                break;
            case 3:
                System.out.println("31 ngay");
                break;
            case 12:
                System.out.println("31 ngay");
                break;
            default:
        }

        if( thang == 1){
            System.out.println("31 ngay");
        } else if (thang ==2) {
            System.out.println("28 hoac 29 ngay");
        } else if (thang == 3) {
            System.out.println("30 ngay");
        } else if (thang == 4) {
            System.out.println("31 ngay");
        }
    }
}
