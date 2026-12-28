package video2;

public class Break {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        for (int i = 1; i< arr.length; i++){
            System.out.println("bat dau in: " + i);
            if(i==6){
                break;
            }
            System.out.println("In xong: " + i);
        }
    }
}
