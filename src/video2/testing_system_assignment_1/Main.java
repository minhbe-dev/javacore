package video2.testing_system_assignment_1;

import video1.testingsystem_assignment_1.Account;

public class Main {
    public static void main(String[] args) {
        Account account2 = new Account();
        if (account2.department == null) {
            System.out.println("Nhân viên này chưa có phòng ban");
        } else {
            System.out.println("Phòng ban của nhân viên này là "
                    + account2.department.departmentName);
        }
    }
}