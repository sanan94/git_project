package lesson10.second;

public class Main {
    public static void main(String[] args) {

        CacheService<Otp> cacheService = new CacheService<>();
        cacheService.store(new Otp(4283));
        System.out.println(cacheService.retrieve());
        cacheService.clear();
        System.out.println(cacheService.retrieve());



        CacheService<UserSession> cacheService1 = new CacheService<>();
        cacheService1.store(new UserSession("004283","145695"));
        System.out.println(cacheService1.retrieve().getSessionId());
        cacheService1.clear();
        System.out.println(cacheService1.retrieve());

    }
}
