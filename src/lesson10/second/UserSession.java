package lesson10.second;

public class UserSession {
    private String userID;
    private String sessionId;

    public UserSession(String userID, String sessionId) {
        this.userID = userID;
        this.sessionId = sessionId;
    }
    public String getUserID() {
        return userID;

    }
    public String getSessionId() {
        return sessionId;
    }
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "UserSession{" +
                "userID='" + userID + '\'' +
                ", sessionId='" + sessionId + '\'' +
                '}';
    }
}
