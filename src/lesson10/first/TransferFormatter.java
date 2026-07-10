package lesson10.first;

public class TransferFormatter implements LogFormatter<TransferLog>{
    @Override
    public String format(TransferLog log) {
        return log.getTrnId() + " " + log.getTrnAmount();
    }
}
