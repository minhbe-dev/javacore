package video2;

public class Continue {
    public static void main(String[] args) {
        int[] mang = {1,2,3,4,5,6,7,8,9};
        for (int i = 1; i< mang.length; i++){
            System.out.println("bat dau in: " + i);
            if(i==6){
                continue;
            }
            System.out.println("In xong: " + i);
        }
    }
}
