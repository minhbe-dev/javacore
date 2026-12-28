
package video2.testing_system_assignment_2;

import video1.testingsystem_assignment_1.Account;
import video1.testingsystem_assignment_1.Department;

public class Program {
    public static void main(String[] args) {

        //Khoi tao 3 department
        Department department1 = new Department();
        Department department2 = new Department();
        Department department3 = new Department();

        department1.departmentID = 1;
        department1.departmentName = "Ke Toan";

        department2.departmentID = 2;
        department2.departmentName = "Hanh Chinh Nhan Su";

        department3.departmentID = 3;
        department3.departmentName = "Bao Ve";

        // Khoi tao 3 account
        Account account2 = new Account();
        Account account3 = new Account();
        Account account4 = new Account();

        account2.email = "minh51@gmail.com";
        account2.fullName = "Truong Tien Minh";
        account2.department = department1;

        account3.email = "chuc811@gmail.com";
        account3.fullName = "Tran Thi Chuc";
        account3.department = department2;

        account4.email = "haiidol@gmail.com";
        account4.fullName = "Nguyen Hoang Hai";
        account4.department = department3;

        // Tao mang chua cac account
        Account[] accArray = {account2, account3, account4};

        // In thong tin cac account ra man hinh
        for (int i = 0; i < accArray.length; i++) {
            System.out.println("Thong tin account thu " + (i + 1));
            System.out.println("Email: " + accArray[i].email);
            System.out.println("Full name: " + accArray[i].fullName);
            System.out.println("Phong ban: " + accArray[i].department.departmentName);
        }
    }
}
