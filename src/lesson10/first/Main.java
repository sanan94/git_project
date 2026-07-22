package lesson10.first;

public class Main {
    public static void main(String[] args) {
        LogService lg =  new LogService();

        UserLog user = new UserLog(4283,"OPEN");
        UserFormatter userFormatter = new UserFormatter();

        TransferLog trnLog = new TransferLog("145263",50);
        TransferFormatter transferFormatter = new TransferFormatter();


        lg.log(trnLog, transferFormatter);
    }
}
