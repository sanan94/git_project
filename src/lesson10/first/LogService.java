package lesson10.first;

public class LogService {
    public <T> void log(T log,
                        LogFormatter<T> LgFormatter) {
        System.out.println(LgFormatter.format(log));
    }
}
