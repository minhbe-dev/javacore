package video3.baitap;

public class Question6 {
    public static void inThongTinAccount(Account[] accounts) {
        for (Account acc : accounts) {
            System.out.println("ID: " + acc.id);
            System.out.println("Email: " + acc.email);
            System.out.println("Username: " + acc.username);
        }
    }

    public static void main(String[] args) {
        Account acc1 = new Account(1, "okebabe@gmail.com", "Minh");
        Account acc2 = new Account(2, "coitranranca@gmail.com", "Nam");
        Account acc3 = new Account(3, "yessir@gmail.com", "An");

        Account[] accounts = {acc1, acc2, acc3};
        inThongTinAccount(accounts);
    }
}
