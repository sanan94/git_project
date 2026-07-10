package lesson10.second;

public interface TemporaryCache<T> {
    void store(T data);
    T retrieve();
    void clear();

}
