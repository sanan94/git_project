package lesson10.second;

public class CacheService<T> implements TemporaryCache<T> {

    private T cachedData;

    @Override
    public void store(T cachedData) {
        this.cachedData = cachedData;
    }

    @Override
    public T retrieve() {
        return cachedData;
    }

    @Override
    public void clear() {
        cachedData  = null;
    }
}
