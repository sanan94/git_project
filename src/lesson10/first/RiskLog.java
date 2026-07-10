package lesson10.first;

public class RiskLog {
    private int riskLevel;
    private String result;

    public  RiskLog(int riskLevel, String result) {
        this.riskLevel = riskLevel;
        this.result = result;
    }

    public int getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(int riskLevel) {
        this.riskLevel = riskLevel;
    }
    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
}
