
package video1.testingsystem_assignment_2_va_3;

import video1.testingsystem_assignment_1.Account;
import video1.testingsystem_assignment_1.Department;
import video1.testingsystem_assignment_1.Group;

public class Program {
    public static void main(String[] args) {

        // Khoi tao 3 object department va gan gia tri cho chung
        Department department1 = new Department();
        Department department2 = new Department();
        Department department3 = new Department();

        department1.departmentID = 1;
        department1.departmentName = "Ke Toan";

        department2.departmentID = 2;
        department2.departmentName = "Hanh Chinh Nhan Su";

        department3.departmentID = 3;
        department3.departmentName = "Bao Ve";

        // Khoi tao 3 object account va gan gia tri cho chung
        Account account2 = new Account();
        Account account3 = new Account();
        Account account4 = new Account();

        account2.accountID = department1.departmentID;
        account2.userName = "minh";

        account3.accountID = 2;
        account3.userName = "chuc";

        account4.accountID = 3;
        account4.userName = "hai";

        Account[] danhSachAccount = {account2,account3,account4};

        // Khoi tao 3 object group va gan gia tri cho chung
        Group group1 = new Group();
        Group group2 = new Group();
        Group group3 = new Group();

        group1.groupID = 1;
        group1.groupName = "Cong viec";

        group2.groupID = 2;
        group2.groupName = "Di choi";

        group3.groupID = 3;
        group3.groupName = "An nhau";

        // In gia tri cua 9 object
        System.out.println(account2.userName);
        System.out.println(account3.userName);
        System.out.println(account4.userName);

        System.out.println(department1.departmentName);
        System.out.println(department2.departmentName);
        System.out.println(department3.departmentName);

        System.out.println(group1.groupName);
        System.out.println(group2.groupName);
        System.out.println(group3.groupName);
    }
}
