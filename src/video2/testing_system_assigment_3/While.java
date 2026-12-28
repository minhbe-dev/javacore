package video2.testing_system_assigment_3;

public class While {
    public static void main(String[] args) {
        Account account1 = new Account();
        Account account2 = new Account();
        Account account3 = new Account();

        account1.accountID = 1;
        account1.userName = "Minh";
        account1.email = "minh@gmail.com";

        account2.accountID = 2;
        account2.userName = "Chuc";
        account2.email = "chuc@gmail.com";

        account3.accountID = 3;
        account3.userName = "Hai";
        account3.email = "hai@gmail.com";

        Account[] accArray = {account1, account2, account3};

        int i = 0;

        while (i < accArray.length) {
            System.out.println(accArray[i].userName);
            i++;
        }
    }
}
