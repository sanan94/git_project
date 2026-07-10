package lesson10.first;

public class TransferLog {
    String trnId;
    double  trnAmount;
    TransferLog(String trnId, double trnAmount) {
        this.trnId = trnId;
        this.trnAmount = trnAmount;
    }

    public String getTrnId() {
        return trnId;
    }

    public void setTrnId(String trnId) {
        this.trnId = trnId;
    }

    public double getTrnAmount() {
        return trnAmount;
    }

    public void setTrnAmount(double trnAmount) {
        this.trnAmount = trnAmount;
    }
}
