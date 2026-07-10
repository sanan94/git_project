package lesson10.second;

public class Otp {
    private int otpCode;

    public Otp(int otpCode) {
        this.otpCode = otpCode;
    }
    public int getOtpCode() {
        return otpCode;
    }
    public void setOtpCode(int otpCode) {
        this.otpCode = otpCode;
    }

    @Override
    public String toString() {
        return "Otp{" +
                "otpCode=" + otpCode +
                '}';
    }


}
