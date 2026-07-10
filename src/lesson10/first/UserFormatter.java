package lesson10.first;

public class UserFormatter implements LogFormatter<UserLog>{
    @Override
    public String format(UserLog userLog) {
        return "USER_LOGIN | userId=" + userLog.getUserID() + " " + userLog.getUserStatus();
    }
}
