package lesson10.first;

public class RiskFormatter implements LogFormatter<RiskLog>{
    @Override
    public String format(RiskLog log) {
        return log.getRiskLevel() + " " + log.getResult();
    }
}
