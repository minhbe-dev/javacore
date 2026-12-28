package video2;

public class Return {
    public static void main(String[] args) {
        int[] mangSoNguyen = {1,2,3,4,5,6,7,8,9};
        for (int i = 1; i< mangSoNguyen.length; i++){
            System.out.println("bat dau in: " + i);
            if(i==6){
                return;
            }
            System.out.println("In xong: " + i);
        }
    }
}
