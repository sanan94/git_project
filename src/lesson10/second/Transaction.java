package lesson10.second;

public class Transaction {
    private String trnId;
    private String trnType;

    public String getTrnId() {
        return trnId;
    }

    public void setTrnId(String trnId) {
        this.trnId = trnId;
    }

    public String getTrnType() {
        return trnType;
    }

    public void setTrnType(String trnType) {
        this.trnType = trnType;
    }

    public Transaction(String trnId, String trnType) {
        this.trnId = trnId;
        this.trnType = trnType;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "trnId='" + trnId + '\'' +
                ", trnType='" + trnType + '\'' +
                '}';
    }
}
