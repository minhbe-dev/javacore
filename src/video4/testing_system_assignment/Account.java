package video4.testing_system_assignment;

import java.util.Date;

public class Account {
    String emai;
    String userName;
    String fullName;
    Date createDate;

    @Override
    public String toString() {
        return "Account{" +
                "emai='" + emai + '\'' +
                ", userName='" + userName + '\'' +
                ", fullName='" + fullName + '\'' +
                ", createDate=" + createDate +
                '}';
    }
}
