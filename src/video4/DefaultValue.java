package video4;

public class DefaultValue {
    public static void main(String[] args) {
        int[] array = new int[5];
        for (int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }

        for (int i = 0; i < array.length; i++){
            array[i] = 101;
        }

        System.out.println("++++++++++++++++++++++++++");

        for (int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }
    }
}
