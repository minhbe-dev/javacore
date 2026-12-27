package video1.testingsystem_assignment_1;

public class Test {
    public static void main(String[] args) {
        Department phongBanIT = new Department();
        phongBanIT.departmentID = 10;
        phongBanIT.departmentName = "Phong ban IT";


        Department phongBanSale = new Department();
        phongBanSale.departmentID = 1;
        phongBanSale.departmentName = "Phong ban Sale";

        Account account1 = new Account();
        account1.accountID = 1;
        account1.email ="truongtienminh0501@gmail.com";
        account1.userName ="truongtienminh";
        account1.fullName = "Truong Tien Minh";
        account1.departmentID = 1;
    }
}
