package lesson10.first;

public class UserLog {
    private int userID;
    private String userStatus;
    public UserLog(int userID, String userStatus) {
        this.userID = userID;
        this.userStatus = userStatus;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(String userStatus) {
        this.userStatus = userStatus;
    }

}
