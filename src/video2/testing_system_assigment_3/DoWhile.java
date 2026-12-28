package video2.testing_system_assigment_3;

public class DoWhile {
    public static void main(String[] args) {
        // Tao 3 object Account
        Account account1 = new Account();
        Account account2 = new Account();
        Account account3 = new Account();

        // Gan gia tri cho account1
        account1.accountID = 1;
        account1.userName = "Minh";
        account1.email = "minh@gmail.com";

        // Gan gia tri cho account2
        account2.accountID = 2;
        account2.userName = "Chuc";
        account2.email = "chuc@gmail.com";

        // Gan gia tri cho account3
        account3.accountID = 3;
        account3.userName = "Hai";
        account3.email = "hai@gmail.com";

        // Tao mang chua 3 account
        Account[] accArray = {account1, account2, account3};

        int i = 0;
        do {
            System.out.println("Account thu " + (i + 1));
            System.out.println("ID: " + accArray[i].accountID);
            System.out.println("Username: " + accArray[i].userName);
            System.out.println("Email: " + accArray[i].email);
            i++;
        } while (i < accArray.length);
    }
}
