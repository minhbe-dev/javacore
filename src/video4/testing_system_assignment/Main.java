package video4.testing_system_assignment;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Account[] account = new Account[5];
        for (int i = 0; i< account.length; i++){
            account[i].emai = "Email" +(i=1);
            account[i].userName = "User name" +(i+1);
            account[i].fullName = "Full name" +(i+1);
            account[i].createDate = new Date();

            System.out.println("Thông tin account thứ" + (i+1));
            System.out.println(account[i].emai);
            System.out.println(account[i].userName);
            System.out.println(account[i].fullName);
            System.out.println(account[i].createDate);
        }
    }
}
